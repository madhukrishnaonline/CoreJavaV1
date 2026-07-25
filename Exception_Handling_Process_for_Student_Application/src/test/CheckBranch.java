package test;

public class CheckBranch 
{
    public boolean verify(String br)
    {
    	return switch(br)
   		{
    	case "CSE" :yield true;
    	case "EEE" :yield true;
    	case "ECE" :yield true;
    	case "CIVIL" :yield true;
    	case "MECH" :yield true;
    	default: yield false;
   		};
    }
}
