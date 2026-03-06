package io.bas.integration.impl.injectors.bas;

import io.bas.config.BASConfig;
import io.bas.database.model.ConnectorInstance;
import io.bas.database.model.Endpoint;
import io.bas.executors.InjectorContext;
import io.bas.injectors.bas.BASImplantContract;
import io.bas.injectors.bas.BASImplantExecutor;
import io.bas.integration.ComponentRequestEngine;
import io.bas.integration.IntegrationInMemory;
import io.bas.integration.QualifiedComponent;
import io.bas.rest.inject.service.InjectService;
import io.bas.service.AssetGroupService;
import io.bas.service.InjectExpectationService;
import io.bas.service.InjectorService;
import io.bas.service.connector_instances.ConnectorInstanceService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BasInjectorIntegration extends IntegrationInMemory {
  public static final String OPENAEV_INJECTOR_NAME = "BAS Implant";
  public static final String OPENAEV_INJECTOR_ID = "49229430-b5b5-431f-ba5b-f36f599b0144";

  private String dlUri(BASConfig openAEVConfig, String platform, String arch) {
    return "\""
        + openAEVConfig.getBaseUrlForAgent()
        + "/api/implant/bas/"
        + platform
        + "/"
        + arch
        + "?injectId=#{inject}&agentId=#{agent}\"";
  }

  @SuppressWarnings("SameParameterValue")
  private String dlVar(BASConfig openAEVConfig, String platform, String arch) {
    return "$url=\""
        + openAEVConfig.getBaseUrl()
        + "/api/implant/bas/"
        + platform
        + "/"
        + arch
        + "?injectId=#{inject}&agentId=#{agent}"
        + "\"";
  }

  private final InjectorService injectorService;
  private final BASImplantContract openAEVImplantContract;
  private final BASConfig openAEVConfig;
  private final InjectorContext injectorContext;
  private final AssetGroupService assetGroupService;
  private final InjectExpectationService injectExpectationService;
  private final InjectService injectService;

  @QualifiedComponent(identifier = {BASImplantContract.TYPE, OPENAEV_INJECTOR_ID})
  private BASImplantExecutor openAEVImplantExecutor;

  public BasInjectorIntegration(
      ComponentRequestEngine componentRequestEngine,
      ConnectorInstance connectorInstance,
      ConnectorInstanceService connectorInstanceService,
      InjectorService injectorService,
      BASImplantContract openAEVImplantContract,
      BASConfig openAEVConfig,
      InjectorContext injectorContext,
      AssetGroupService assetGroupService,
      InjectExpectationService injectExpectationService,
      InjectService injectService) {
    super(componentRequestEngine, connectorInstance, connectorInstanceService);
    this.injectorService = injectorService;
    this.openAEVImplantContract = openAEVImplantContract;
    this.openAEVConfig = openAEVConfig;
    this.injectorContext = injectorContext;
    this.assetGroupService = assetGroupService;
    this.injectExpectationService = injectExpectationService;
    this.injectService = injectService;
  }

  @Override
  protected void innerStart() throws Exception {
    Map<String, String> executorCommands = buildExecutorCommands(openAEVConfig);
    Map<String, String> executorClearCommands = buildExecutorClearCommands();

    injectorService.registerBuiltinInjector(
        OPENAEV_INJECTOR_ID,
        OPENAEV_INJECTOR_NAME,
        openAEVImplantContract,
        false,
        "simulation-implant",
        executorCommands,
        executorClearCommands,
        true,
        List.of());
    this.openAEVImplantExecutor =
        new BASImplantExecutor(
            injectorContext, assetGroupService, injectExpectationService, injectService);
  }

  @Override
  protected void innerStop() {
    // TODO
  }

  private Map<String, String> buildExecutorCommands(BASConfig cfg) {
    Map<String, String> commands = new HashMap<>();
    String tokenVar = "token=\"" + cfg.getAdminToken() + "\"";
    String serverVar = "server=\"" + cfg.getBaseUrlForAgent() + "\"";
    String maxSizeVar = "max_size=\"" + cfg.getLogsMaxSize() + "\"";
    String unsecuredCertificateVar =
        "unsecured_certificate=\"" + cfg.isUnsecuredCertificate() + "\"";
    String withProxyVar = "with_proxy=\"" + cfg.isWithProxy() + "\"";
    commands.put(
        Endpoint.PLATFORM_TYPE.Windows.name() + "." + Endpoint.PLATFORM_ARCH.x86_64,
        "[Net.ServicePointManager]::SecurityProtocol += [Net.SecurityProtocolType]::Tls12;$x=\"#{location}\";$location=$x.Replace(\"\\bas-agent-caldera.exe\", \"\");[Environment]::CurrentDirectory = $location;$filename=\"bas-implant-#{inject}-agent-#{agent}.exe\";$"
            + tokenVar
            + ";$"
            + serverVar
            + ";$"
            + unsecuredCertificateVar
            + ";$"
            + withProxyVar
            + ";$"
            + maxSizeVar
            + ";"
            + dlVar(cfg, "windows", "x86_64")
            + ";$wc=New-Object System.Net.WebClient;$data=$wc.DownloadData($url);[io.file]::WriteAllBytes($filename,$data) | Out-Null;Remove-NetFirewallRule -DisplayName \"Allow BAS Inbound\";New-NetFirewallRule -DisplayName \"Allow BAS Inbound\" -Direction Inbound -Program \"$location\\$filename\" -Action Allow | Out-Null;Remove-NetFirewallRule -DisplayName \"Allow BAS Outbound\";New-NetFirewallRule -DisplayName \"Allow BAS Outbound\" -Direction Outbound -Program \"$location\\$filename\" -Action Allow | Out-Null;Start-Process -FilePath \"$location\\$filename\" -ArgumentList \"--uri $server --token $token --unsecured-certificate $unsecured_certificate --with-proxy $with_proxy --agent-id #{agent} --inject-id #{inject}\" -WindowStyle hidden;");
    commands.put(
        Endpoint.PLATFORM_TYPE.Windows.name() + "." + Endpoint.PLATFORM_ARCH.arm64,
        "[Net.ServicePointManager]::SecurityProtocol += [Net.SecurityProtocolType]::Tls12;$x=\"#{location}\";$location=$x.Replace(\"\\bas-agent-caldera.exe\", \"\");[Environment]::CurrentDirectory = $location;$filename=\"bas-implant-#{inject}-agent-#{agent}.exe\";$"
            + tokenVar
            + ";$"
            + serverVar
            + ";$"
            + unsecuredCertificateVar
            + ";$"
            + withProxyVar
            + ";$"
            + maxSizeVar
            + ";"
            + dlVar(cfg, "windows", "arm64")
            + ";$wc=New-Object System.Net.WebClient;$data=$wc.DownloadData($url);[io.file]::WriteAllBytes($filename,$data) | Out-Null;Remove-NetFirewallRule -DisplayName \"Allow BAS Inbound\";New-NetFirewallRule -DisplayName \"Allow BAS Inbound\" -Direction Inbound -Program \"$location\\$filename\" -Action Allow | Out-Null;Remove-NetFirewallRule -DisplayName \"Allow BAS Outbound\";New-NetFirewallRule -DisplayName \"Allow BAS Outbound\" -Direction Outbound -Program \"$location\\$filename\" -Action Allow | Out-Null;Start-Process -FilePath \"$location\\$filename\" -ArgumentList \"--uri $server --token $token --unsecured-certificate $unsecured_certificate --with-proxy $with_proxy --agent-id #{agent} --inject-id #{inject}\" -WindowStyle hidden;");
    commands.put(
        Endpoint.PLATFORM_TYPE.Linux.name() + "." + Endpoint.PLATFORM_ARCH.x86_64,
        "x=\"#{location}\";location=$(echo \"$x\" | sed \"s#/bas-caldera-agent##\");filename=bas-implant-#{inject}-agent-#{agent};"
            + serverVar
            + ";"
            + tokenVar
            + ";"
            + unsecuredCertificateVar
            + ";"
            + withProxyVar
            + ";"
            + maxSizeVar
            + ";curl -s -X GET "
            + dlUri(cfg, "linux", "x86_64")
            + " > $location/$filename;chmod +x $location/$filename;$location/$filename --uri $server --token $token --unsecured-certificate $unsecured_certificate --with-proxy $with_proxy --agent-id #{agent} --inject-id #{inject} &");
    commands.put(
        Endpoint.PLATFORM_TYPE.Linux.name() + "." + Endpoint.PLATFORM_ARCH.arm64,
        "x=\"#{location}\";location=$(echo \"$x\" | sed \"s#/bas-caldera-agent##\");filename=bas-implant-#{inject}-agent-#{agent};"
            + serverVar
            + ";"
            + tokenVar
            + ";"
            + unsecuredCertificateVar
            + ";"
            + withProxyVar
            + ";"
            + maxSizeVar
            + ";curl -s -X GET "
            + dlUri(cfg, "linux", "arm64")
            + " > $location/$filename;chmod +x $location/$filename;$location/$filename --uri $server --token $token --unsecured-certificate $unsecured_certificate --with-proxy $with_proxy --agent-id #{agent} --inject-id #{inject} &");
    commands.put(
        Endpoint.PLATFORM_TYPE.MacOS.name() + "." + Endpoint.PLATFORM_ARCH.x86_64,
        "x=\"#{location}\";location=$(echo \"$x\" | sed \"s#/bas-caldera-agent##\");filename=bas-implant-#{inject}-agent-#{agent};"
            + serverVar
            + ";"
            + tokenVar
            + ";"
            + unsecuredCertificateVar
            + ";"
            + withProxyVar
            + ";"
            + maxSizeVar
            + ";curl -s -X GET "
            + dlUri(cfg, "macos", "x86_64")
            + " > $location/$filename;chmod +x $location/$filename;$location/$filename --uri $server --token $token --unsecured-certificate $unsecured_certificate --with-proxy $with_proxy --agent-id #{agent} --inject-id #{inject} &");
    commands.put(
        Endpoint.PLATFORM_TYPE.MacOS.name() + "." + Endpoint.PLATFORM_ARCH.arm64,
        "x=\"#{location}\";location=$(echo \"$x\" | sed \"s#/bas-caldera-agent##\");filename=bas-implant-#{inject}-agent-#{agent};"
            + serverVar
            + ";"
            + tokenVar
            + ";"
            + unsecuredCertificateVar
            + ";"
            + withProxyVar
            + ";$"
            + maxSizeVar
            + ";curl -s -X GET "
            + dlUri(cfg, "macos", "arm64")
            + " > $location/$filename;chmod +x $location/$filename;$location/$filename --uri $server --token $token --unsecured-certificate $unsecured_certificate --with-proxy $with_proxy --agent-id #{agent} --inject-id #{inject} &");

    return commands;
  }

  private Map<String, String> buildExecutorClearCommands() {
    Map<String, String> clear = new HashMap<>();
    clear.put(
        Endpoint.PLATFORM_TYPE.Windows.name() + "." + Endpoint.PLATFORM_ARCH.x86_64,
        "$x=\"#{location}\";$location=$x.Replace(\"\\bas-agent-caldera.exe\", \"\");[Environment]::CurrentDirectory = $location;cd \"$location\";Get-ChildItem -Recurse -Filter *implant* | Remove-Item");
    clear.put(
        Endpoint.PLATFORM_TYPE.Windows.name() + "." + Endpoint.PLATFORM_ARCH.arm64,
        "$x=\"#{location}\";$location=$x.Replace(\"\\bas-agent-caldera.exe\", \"\");[Environment]::CurrentDirectory = $location;cd \"$location\";Get-ChildItem -Recurse -Filter *implant* | Remove-Item");
    clear.put(
        Endpoint.PLATFORM_TYPE.Linux.name() + "." + Endpoint.PLATFORM_ARCH.x86_64,
        "x=\"#{location}\";location=$(echo \"$x\" | sed \"s#/bas-caldera-agent##\");cd \"$location\"; rm *implant*");
    clear.put(
        Endpoint.PLATFORM_TYPE.Linux.name() + "." + Endpoint.PLATFORM_ARCH.arm64,
        "x=\"#{location}\";location=$(echo \"$x\" | sed \"s#/bas-caldera-agent##\");cd \"$location\"; rm *implant*");
    clear.put(
        Endpoint.PLATFORM_TYPE.MacOS.name() + "." + Endpoint.PLATFORM_ARCH.x86_64,
        "x=\"#{location}\";location=$(echo \"$x\" | sed \"s#/bas-caldera-agent##\");cd \"$location\"; rm *implant*");
    clear.put(
        Endpoint.PLATFORM_TYPE.MacOS.name() + "." + Endpoint.PLATFORM_ARCH.arm64,
        "x=\"#{location}\";location=$(echo \"$x\" | sed \"s#/bas-caldera-agent##\");cd \"$location\"; rm *implant*");

    return clear;
  }
}
