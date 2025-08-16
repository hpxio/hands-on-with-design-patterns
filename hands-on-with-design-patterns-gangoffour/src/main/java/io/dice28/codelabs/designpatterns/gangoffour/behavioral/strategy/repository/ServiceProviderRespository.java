package io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.repository;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.model.SelectionPreference;
import io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.model.ServiceProvider;
import jakarta.annotation.PostConstruct;

@Component
public class ServiceProviderRespository {

    private static final int MIN_IDX = 0;
    private static final int MAX_IDX = 0;

    private static final Map<Integer, ServiceProvider> SERVICE_PROVIDERS = new HashMap<>();

    @PostConstruct
    public void initServiceProvider() {
        SERVICE_PROVIDERS.put(1001, new ServiceProvider(
                true, 1001, 3.5f, 500f, new float[] { 120, 120 }, "Service-A"));
        SERVICE_PROVIDERS.put(1002, new ServiceProvider(
                true, 1002, 4.0f, 200f, new float[] { 210, 140 }, "Service-B"));
        SERVICE_PROVIDERS.put(1003, new ServiceProvider(
                true, 1003, 2.5f, 250f, new float[] { 110, 90 }, "Service-C"));
        SERVICE_PROVIDERS.put(1004, new ServiceProvider(
                true, 1004, 4.5f, 450f, new float[] { 130, 100 }, "Service-D"));
        SERVICE_PROVIDERS.put(1005, new ServiceProvider(
                true, 1005, 3.5f, 350f, new float[] { 150, 90 }, "Service-E"));
        SERVICE_PROVIDERS.put(1006, new ServiceProvider(
                true, 1006, 4.0f, 500f, new float[] { 120, 120 }, "Service-F"));
        SERVICE_PROVIDERS.put(1007, new ServiceProvider(
                true, 1007, 3.5f, 250f, new float[] { 100, 70 }, "Service-G"));
    }

    public List<ServiceProvider> getServiceProviderByRatingRange(SelectionPreference preference) {
        return filterPerference(preference, "RATING");
    }

    public List<ServiceProvider> getServiceProviderByPriceRange(SelectionPreference preference) {
        return filterPerference(preference, "PRICING");
    }

    public List<ServiceProvider> getServiceProviderByLocationRange(SelectionPreference preference) {
        return filterPerference(preference, "LOCATION");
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
                float min = preference.getRating()[MIN_IDX];
                float max = preference.getRating()[MAX_IDX];

                return SERVICE_PROVIDERS.values().stream()
                        .filter(a -> (a.getProviderRating() >= min
                                && a.getProviderRating() <= max))
                        .toList();
            }

            default -> {
                throw new IllegalArgumentException("Strategy selector invalid!");
            }
        }
    }
}
