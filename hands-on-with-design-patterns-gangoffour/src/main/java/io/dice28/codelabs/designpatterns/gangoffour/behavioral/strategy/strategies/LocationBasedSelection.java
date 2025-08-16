package io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.strategies;

import java.util.List;

import org.springframework.stereotype.Component;

import io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.StrategyProvider;
import io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.model.SelectionPreference;
import io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.model.ServiceProvider;
import io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.repository.ServiceProviderRespository;

@Component
public class LocationBasedSelection implements StrategyProvider {
    private final ServiceProviderRespository respository;

    public LocationBasedSelection(ServiceProviderRespository respository) {
        this.respository = respository;
    }

    @Override
    public List<ServiceProvider> select(SelectionPreference preference) {
        return respository.getServiceProviderByLocationRange(preference);
    }
}
