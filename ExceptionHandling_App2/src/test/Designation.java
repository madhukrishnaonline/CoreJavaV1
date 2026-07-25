package test;
public class Designation {
  public boolean verify(String desg) {
	  return switch(desg) {
	  case "ME": yield true;
	  case "SE": yield true;
	  case "TE": yield true;
	  default:yield false;
	  };
  }
}
