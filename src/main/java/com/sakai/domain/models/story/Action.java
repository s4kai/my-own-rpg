package com.sakai.domain.models.story;

import com.sakai.domain.models.core.ActionDifficulty;
import com.sakai.domain.models.core.ActionResult;
import lombok.Data;

@Data
public class Action {
    private int CD;
    private String action;
    private String attribute;
    private String risk;
    private String reason;

    private Integer total;
    private Boolean result;

    public Action(String action){
        this.action = action;
    }

    public void setDifficulty(ActionDifficulty difficulty){
        this.CD = difficulty.getCD();
        this.attribute = difficulty.getAttribute();
        this.risk = difficulty.getRisk();
        this.reason = difficulty.getReason();
    }

    public void setResult(ActionResult result){
        this.total = result.getTotal();
        this.result = result.getResult();
    }

}
