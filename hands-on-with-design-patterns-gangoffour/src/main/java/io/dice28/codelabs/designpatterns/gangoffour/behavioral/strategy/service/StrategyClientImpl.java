package io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.service;

import java.util.List;

import org.springframework.stereotype.Service;

import io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.StrategyClient;
import io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.StrategyProvider;
import io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.model.SelectionPreference;
import io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.model.ServiceProvider;

@Service
public class StrategyClientImpl implements StrategyClient {

    @Override
    public List<ServiceProvider> findServiceProvider(
            SelectionPreference preference, StrategyProvider strategyProvider) {
        /* execute additional business logic then call strategy provider */
        return strategyProvider.select(preference);
    }
}
