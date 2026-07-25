class Java {
   public static void main(String[] args) {

     Class.forName("oracle.jdbc.driver.OracleDriver");
     Connection c = DriverManager.getConnection("","","");
     System.out.println("Connection Established Successfully...");
   }
}