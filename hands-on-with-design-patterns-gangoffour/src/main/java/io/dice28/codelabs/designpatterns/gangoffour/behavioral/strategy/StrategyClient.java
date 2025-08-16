package io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy;

import java.util.List;

import io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.model.SelectionPreference;
import io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.model.ServiceProvider;

public interface StrategyClient {
    List<ServiceProvider> findServiceProvider(
            SelectionPreference preference, StrategyProvider strategyProvider);
}
