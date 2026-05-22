package com.tapisserie.dto;

import java.util.List;

public record AiSuggestResponse(
        String suggestion,
        List<String> colors
) {}
