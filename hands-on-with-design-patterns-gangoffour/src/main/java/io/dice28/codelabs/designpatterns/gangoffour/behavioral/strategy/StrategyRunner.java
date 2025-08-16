package io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy;

import java.util.List;

import org.springframework.stereotype.Component;

import io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.model.SelectionPreference;
import io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.model.ServiceProvider;
import io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.strategies.RatingBasedSelection;

@Component
public class StrategyRunner {

    private final StrategyClient strategyClient;

    private final StrategyProvider strategyProvider;

    public StrategyRunner(StrategyClient strategyClient,
            RatingBasedSelection ratingBasedStrategyProvider) {
        this.strategyClient = strategyClient;
        this.strategyProvider = ratingBasedStrategyProvider;
    }

    public void runStrategyDemo() {
        SelectionPreference preference = SelectionPreference.builder().rating(new float[] { 3.5f, 4.5f }).build();
        List<ServiceProvider> result = strategyClient.findServiceProvider(preference, strategyProvider);
        result.forEach(System.out::println);
    }
}
