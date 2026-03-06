<h1 align="center">
  <a href="https://bas.io"><img src="./.github/img/logo_bas.png" alt="BAS"></a>
</h1>
<p align="center">
  <a href="https://bas.io" alt="Website"><img src="https://img.shields.io/badge/website-bas.io-blue.svg" /></a>
  <a href="https://docs.bas.io" alt="Documentation"><img src="https://img.shields.io/badge/documentation-latest-orange.svg" /></a>
  <a href="https://community.filigran.io" alt="Slack"><img src="https://img.shields.io/badge/slack-3K%2B%20members-4A154B" /></a>
  <a href="https://drone.filigran.io/BAS-Platform/bas"><img src="https://drone.filigran.io/api/badges/BAS-Platform/bas/status.svg" /></a>
  <a href="https://codecov.io/gh/BAS-Platform/bas"><img src="https://codecov.io/gh/BAS-Platform/bas/graph/badge.svg" /></a>
  <a href="https://deepscan.io/dashboard#view=project&tid=11710&pid=14631&bid=276803"><img src="https://deepscan.io/api/teams/11710/projects/14631/branches/276803/badge/grade.svg" alt="DeepScan grade"></a>
  <a href="https://hub.docker.com/u/bas" alt="Docker pulls"><img src="https://img.shields.io/docker/pulls/bas/platform" /></a>
</p>

## Introduction

BAS is an open source platform allowing organizations to plan, schedule and conduct cyber adversary simulation
campaigns and tests.

![Screenshot](./.github/img/screenshot.png "Screenshot")

## Objective

The goal is to create a powerful, reliable and open source tool to effectively plan and play all types of simulations,
training and exercises from the technical level to the strategic one. Also, the platform is able to give you a proper
overview of any security gaps regarding actual threats with knowledge coming from
the [OpenCTI platform](https://opencti.io).

BAS aims to respond to these issues, which not only concern state services but also many private organizations. With
different modules (scenarios, teams, simulations, verification of means of communication, encryption, etc.), the
platform offers advantages such as collaborative work, real-time monitoring, statistics or the management of feedback.

Finally, BAS supports different types of inject, allowing the tool to be integrated with emails, SMS platforms,
social medias, alarm systems, etc. All currently supported integration can be found in
the [BAS ecosystem](https://docs.bas.io/latest/development/injectors/).

## Editions of the platform

BAS platform has 2 different editions: Community (CE) and Enterprise (EE). The purpose of the Enterprise Edition is
to provide [additional and powerful features](https://filigran.io/offering/subscribe) which require specific investments
in research and development. You can enable the Enterprise Edition directly in the settings of the platform.

* BAS Community Edition, licensed under the [Apache 2, Version 2.0 license](LICENSE).
* BAS Enterprise Edition, licensed under the [Enterprise Edition license](LICENSE).

To understand what BAS Enterprise Edition brings in terms of features, just check
the [Enterprise Editions page](https://filigran.io/offering/subscribe) on the Filigran website. You can also try this
edition by enabling it in the settings of the platform.

## Documentation and demonstration

If you want to know more on BAS, you can read the [documentation on the tool](https://docs.bas.io). If you wish
to discover how the BAS platform is working, a [demonstration instance](https://demo.bas.io) is available and
open to everyone. This instance is reset every night and is based on reference data maintained by the BAS
developers.

## Releases download

The releases are available on the [Github releases page](https://github.com/BAS-Platform/bas/releases). You can
also access the [rolling release package](https://releases.bas.io) generated from the master branch of the
repository.

## Installation

All you need to install the BAS platform can be found in
the [official documentation](https://docs.bas.io/latest/deployment/installation/). For installation, you can:

* [Use Docker](https://docs.bas.io/latest/deployment/installation/#using-docker)
* [Install manually](https://docs.bas.io/latest/deployment/installation/#manual-installation)

## Contributing

### Code of Conduct

BAS has adopted a [Code of Conduct](CODE_OF_CONDUCT.md) that we expect project participants to adhere to. Please
read the [full text](CODE_OF_CONDUCT.md) so that you can understand what actions will and will not be tolerated.

### Contributing Guide

Read our [contributing guide](CONTRIBUTING.md) to learn about our development process, how to propose bugfixes and
improvements, and how to build and test your changes to BAS.

### Beginner friendly issues

To help you get you familiar with our contribution process, we have a list
of [beginner friendly issues](https://github.com/BAS-Platform/bas/labels/good%20first%20issue) which are
fairly easy to implement. This is a great place to get started.

### Development

If you want to actively help BAS, we created
a [dedicated documentation](https://docs.bas.io/latest/development/environment_ubuntu/) about the
deployment of a development environment and how to start the source code modification.

## Community

### Status & bugs

Currently BAS is under heavy development, if you wish to report bugs or ask for new features, you can directly use
the [Github issues module](https://github.com/BAS-Platform/bas/issues).

### Discussion

If you need support or you wish to engage a discussion about the BAS platform, feel free to join us on
our [Slack channel](https://community.filigran.io). You can also send us an email to contact@filigran.io.

## About

### Authors

BAS is a product designed and developed by the company [Filigran](https://filigran.io).

<a href="https://filigran.io" alt="Filigran"><img src="./.github/img/logo_filigran.png" width="300" /></a>

### Data Collection

#### Usage telemetry

To improve the features and the performances of BAS, the platform collects anonymous statistical data related to its
usage and health.

You can find all the details on collected data and associated usage in
the [usage telemetry documentation](https://docs.bas.io/latest/reference/deployment/telemetry/).