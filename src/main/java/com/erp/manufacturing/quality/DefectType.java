package com.erp.manufacturing.quality;

import com.erp.manufacturing.production.Stage.StageName;

public enum DefectType {
	 SCORCHING(StageName.MIXING),
	    BLOOMING(StageName.MIXING),

	  
	    LUMPS(StageName.EXTRUSION),
	    DIE_SWELL(StageName.EXTRUSION),
	    LENGTH_MISMATCH(StageName.EXTRUSION),
	    WIDTH_MISMATCH(StageName.EXTRUSION),
	    WEIGHT_MISMATCH(StageName.EXTRUSION),

	    
	    UNDER_CURE(StageName.CURING_PRESS),
	    OVER_CURE(StageName.CURING_PRESS),

	   
	    SIDE_CUT(StageName.INSPECTION),
	    PATTERN_MISMATCH(StageName.INSPECTION),

	 
	    EXCESS_SANDING(StageName.SANDING),
	    WRONG_SIDE_SANDING(StageName.SANDING),


	    PACKAGE_WEIGHT_MISMATCH(StageName.PACKING),

	
	    OTHER(null);

	    private final StageName stage;

	    DefectType(StageName stage) {
	        this.stage = stage;
	    }

	    public StageName getStage() {
	        return stage;
	    }

	    public boolean isValidFor(StageName stageName) {
	        return stage == null || stage == stageName;
	    }
}
