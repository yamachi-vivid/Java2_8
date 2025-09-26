
public class Exp8_store {
	public static void main(String[] args) {
		
		Exp8_food plane = new Exp8_food();
		
		plane.name = "ハンバーガー";
		plane.value = 190;
		plane.calorie = 259;
		
		System.out.print("品名：" + plane.name);
		System.out.print("値段：" + plane.value);
		System.out.println("カロリー：" + plane.calorie);
		
		Exp8_food tsukimi = new Exp8_food();
		
		tsukimi.name = "月見バーガー";
		tsukimi.value = 440;
		tsukimi.calorie = 401;
		
		System.out.print("品名：" + tsukimi.name);
		System.out.print("値段：" + tsukimi.value);
		System.out.println("カロリー：" + tsukimi.calorie);
		
		Exp8_food newProduct = new Exp8_food();
		
		System.out.print("品名：" + newProduct.name);
		System.out.print("値段：" + newProduct.value);
		System.out.println("カロリー：" + newProduct.calorie);
		
	}
}
