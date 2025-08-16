package io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class ServiceProvider {
    private boolean active;
    private int providerId;
    private float providerRating;
    private float providerBasePrice;
    private float[] providerLocation;
    private String providerName;
}
