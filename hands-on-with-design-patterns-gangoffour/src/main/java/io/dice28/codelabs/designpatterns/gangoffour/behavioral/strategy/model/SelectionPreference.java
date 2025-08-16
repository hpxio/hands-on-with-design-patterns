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
public class SelectionPreference {
    private float[] location;
    private float[] rating;
    private float[] price;
}
