FROM node:22.16.0-alpine3.20 AS front-builder
WORKDIR /opt/bas-build/bas-front
COPY bas-front/packages ./packages
COPY bas-front/.yarn ./.yarn
COPY bas-front/package.json bas-front/yarn.lock bas-front/.yarnrc.yml ./
RUN yarn install
COPY bas-front /opt/bas-build/bas-front
RUN yarn build

FROM maven:3.9.12-eclipse-temurin-21 AS api-builder
WORKDIR /opt/bas-build/bas
COPY bas-model ./bas-model
COPY bas-framework ./bas-framework
COPY bas-api ./bas-api
COPY pom.xml ./pom.xml
COPY --from=front-builder /opt/bas-build/bas-front/builder/prod/build ./bas-front/builder/prod/build
RUN mvn install -DskipTests -Dmaven.test.skip=true -Pdev

FROM eclipse-temurin:21.0.10_7-jre AS app
RUN DEBIAN_FRONTEND=noninteractive apt-get update -q && DEBIAN_FRONTEND=noninteractive apt-get install -qq -y tini && rm -rf /var/lib/apt/lists/*
COPY --from=api-builder /opt/bas-build/bas/bas-api/target/bas-api.jar ./
ENTRYPOINT ["/usr/bin/tini", "--"]
CMD ["java", "-jar", "bas-api.jar"]
