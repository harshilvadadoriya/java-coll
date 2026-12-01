class st_nonst{
	public static void main(String args[]){
		staticf();
		st_nonst obj=new st_nonst();
		obj.nonstaticf();
	}
	
	static void staticf(){
		System.out.println("this is static function.");
	}
	
	void nonstaticf(){
		System.out.println("this is non static function.");

		
	}
}