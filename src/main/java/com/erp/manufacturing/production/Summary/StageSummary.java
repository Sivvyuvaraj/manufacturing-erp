package com.erp.manufacturing.production.Summary;

import com.erp.manufacturing.production.Stage.StageName;

public record StageSummary( StageName stage,
        int input,
        int good,
        int scrap,
        int inRepair) {

}
