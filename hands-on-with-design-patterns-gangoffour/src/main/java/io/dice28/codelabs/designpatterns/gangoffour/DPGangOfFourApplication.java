package io.dice28.codelabs.designpatterns.gangoffour;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.dice28.codelabs.designpatterns.gangoffour.behavioral.strategy.StrategyRunner;

@SpringBootApplication
public class DPGangOfFourApplication implements CommandLineRunner{

	@Autowired
	private StrategyRunner strategyRunner;

	public static void main(String[] args) {
		SpringApplication.run(DPGangOfFourApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		strategyRunner.runStrategyDemo();
	}
}
