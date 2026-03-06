package io.bas.rest.channel;

import static io.bas.injectors.channel.ChannelContract.CHANNEL_PUBLISH;
import static io.bas.rest.channel.ChannelHelper.enrichArticleWithVirtualPublication;
import static io.bas.rest.scenario.ScenarioApi.SCENARIO_URI;

import io.bas.aop.RBAC;
import io.bas.database.model.Action;
import io.bas.database.model.Article;
import io.bas.database.model.Inject;
import io.bas.database.model.ResourceType;
import io.bas.database.repository.ArticleRepository;
import io.bas.database.repository.InjectRepository;
import io.bas.database.specification.ArticleSpecification;
import io.bas.database.specification.InjectSpecification;
import io.bas.rest.channel.output.ArticleOutput;
import io.bas.rest.helper.RestBehavior;
import jakarta.validation.constraints.NotBlank;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ScenarioArticleApi extends RestBehavior {

  private final InjectRepository injectRepository;
  private final ArticleRepository articleRepository;

  @GetMapping(SCENARIO_URI + "/{scenarioId}/articles")
  @RBAC(
      resourceId = "#scenarioId",
      actionPerformed = Action.READ,
      resourceType = ResourceType.SCENARIO)
  @Transactional(readOnly = true)
  public Iterable<ArticleOutput> scenarioArticles(@PathVariable @NotBlank final String scenarioId) {
    List<Inject> injects =
        this.injectRepository.findAll(
            InjectSpecification.fromScenario(scenarioId)
                .and(InjectSpecification.fromContract(CHANNEL_PUBLISH)));
    List<Article> articles =
        this.articleRepository.findAll(ArticleSpecification.fromScenario(scenarioId));
    return enrichArticleWithVirtualPublication(injects, articles, this.mapper).stream()
        .map(ArticleOutput::from)
        .toList();
  }
}
