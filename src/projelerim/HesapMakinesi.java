package projelerim;

import java.util.Scanner;

public class HesapMakinesi {

	public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
	int sayi1,sayi2,secim ;
	System.out.println("İlk Sayısı Giriniz : ");
	sayi1 = scan.nextInt();
	System.out.print("\n İkinci Sayıyı Giriniz : ");
	sayi2 = scan.nextInt();
	System.out.println("\n Lütfen Yapmak İstediğiniz İşlemi Seçiniz : ");
	System.out.println("1- Toplama\n 2- Çıkarma\n 3- Çarpma\n 4- Bölme");
	System.out.println("Seçiminiz : ");
	secim = scan.nextInt();
	
	
	if (secim == 1) {
		System.out.println("Toplama : " + (sayi1+sayi2));
	}
	else if (secim == 2) {
		System.out.println("Çıkarma : " + (sayi1-sayi2));
	}
	else if (secim == 3) {
		System.out.println("Çarpma : " + (sayi1*sayi2));
	}
	else if (secim == 4){
		if (sayi2 == 0) {
		System.out.println("İkinci Sayı 0'a Eşittir Ve Sonuç Belirsizdir !");
		}else {
		System.out.println("Bölme : " + (sayi1/sayi2));
		}
	} else {
		System.out.println("Geçersiz bir işlem girdiniz tekrar deneyiniz !");
	}
	

	}

}
