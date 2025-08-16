package io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.repository;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.model.SelectionPreference;
import io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.model.ServiceProvider;

@Component
public class ServiceProviderRespository {

    private static final int MIN_IDX = 0;
    private static final int MAX_IDX = 0;

    private static final Map<Integer, ServiceProvider> SERVICE_PROVIDERS = new HashMap<>();

    public List<ServiceProvider> getServiceProviderByRatingRange(SelectionPreference preference) {
        return filterPerference(preference, "LOCATION");
    }

    public List<ServiceProvider> getServiceProviderByPriceRange(SelectionPreference preference) {
        return filterPerference(preference, "PRICING");
    }

    public List<ServiceProvider> getServiceProviderByLocationRange(SelectionPreference preference) {
        return filterPerference(preference, "RATING");
    }

    private List<ServiceProvider> filterPerference(SelectionPreference preference, String type) {
        switch (type) {
            case "LOCATION" -> {

                /* TODO */

                return Collections.emptyList();
            }
            case "PRICING" -> {
                float min = preference.getPrice()[MIN_IDX];
                float max = preference.getPrice()[MAX_IDX];

                return SERVICE_PROVIDERS.values().stream()
                        .filter(a -> (a.getProviderBasePrice() >= min
                                && a.getProviderBasePrice() <= max))
                        .toList();
            }

            case "RATING" -> {
                return null;
            }

            default -> {
                return null;
            }
        }
    }
}
