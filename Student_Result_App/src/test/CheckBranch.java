package test;
public class CheckBranch {
    public boolean verify(String brnch) {
    	return switch(brnch) {
    	case "MPCs":yield true;
    	case "MPC"  :yield true;
    	case "MSCs":yield true;
    	case "MCCs":yield true;
    	default :yield false;
    	};
    }
}
