
public class TestDemo3 {

	public static void main(String[] args) {
		int [] numbers= {7,4,3,1,8,9,5};
		int min=numbers[0];
		int max=numbers[0];
		for(int i=0; i<numbers.length;i++) {
			if(numbers[i]<min) {
				min=numbers[i];
			} if(numbers[i]>max) {
				max=numbers[i];
			}
		}
		System.out.println("minimum number"+min);
		System.out.println("maximum number"+max);

	}

}
