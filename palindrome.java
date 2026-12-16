class palindrome{
	public static void main(String[] args){
		int a=123;
		int r,s=0;
		int k=a;
		while(a>0){
			r=a%10;
			s=s*10+r;
			a=a/10;
		}
		if(k==s){
			System.out.println( s + "palindrome number");
		}else{
			System.out.println(s + " Not palindrome number");
		}
 }
}