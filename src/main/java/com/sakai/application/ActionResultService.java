package com.sakai.application;

import com.sakai.domain.models.core.ActionDifficulty;
import com.sakai.domain.models.core.ActionResult;
import com.sakai.domain.models.core.GameState;
import org.springframework.stereotype.Service;

@Service
public class ActionResultService {
	public ActionResult calculate(ActionDifficulty difficulty, GameState gameState){
		int roll = DiceService.rollD20();
		int total = roll + 1;

		boolean success = total >= difficulty.getCD();

		return new ActionResult(total, success);
	}

}
