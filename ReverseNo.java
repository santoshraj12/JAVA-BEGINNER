class ReverseNo{
	public static void main(String[] args){
		int a=123;
		int reverse=0,r;
		while(a>0){
			r=a%10;
			reverse=reverse * 10 + r;
			a=a/10;
		}
		System.out.println(reverse);
	}
}