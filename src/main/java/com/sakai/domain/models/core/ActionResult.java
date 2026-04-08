package com.sakai.domain.models.core;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ActionResult {
	private Integer total;
	private Boolean result;
}
