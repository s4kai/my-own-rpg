package com.sakai.domain.models.core;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class TurnSummary {
	@Setter
	private String narration;
	@Setter
	private String tone;

	private int totalDamage = 0;
	private final List<String> logs = new ArrayList<>();

	public void addDamage(int damage) { this.totalDamage += damage; }
	public void addLog(String log) { this.logs.add(log); }
}
