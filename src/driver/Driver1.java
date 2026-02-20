import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Driver1 {

	private static class Item {
		String menu;
		int porsiTotal;
		int hargaSatuan;
		int subtotal;

		Item(String menu, int porsiTotal, int hargaSatuan, int subtotal) {
			this.menu = menu;
			this.porsiTotal = porsiTotal;
			this.hargaSatuan = hargaSatuan;
			this.subtotal = subtotal;
		}
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		List<Item> items = new ArrayList<>();

		int totalSebelumDiskon = 0;

		while (scanner.hasNext()) {
			String kode = scanner.next().trim();

			if (kode.equalsIgnoreCase("END")) {
				break;
			}

			if (!scanner.hasNextInt()) {
				break;
			}
			int porsiButet = scanner.nextInt();

			String namaMenu = getNamaMenu(kode);
			int harga = getHargaMenu(kode);

			if (namaMenu == null || harga == 0) {
				continue;
			}

			int porsiTotal = porsiButet * 3; // 1 (Butet) + 2 (Ucok)
			int subtotal = porsiTotal * harga;

			items.add(new Item(namaMenu, porsiTotal, harga, subtotal));
			totalSebelumDiskon += subtotal;
		}

		int diskonPersen = getDiskonPersen(totalSebelumDiskon);
		int jumlahDiskon = totalSebelumDiskon * diskonPersen / 100;
		int totalPembayaran = totalSebelumDiskon - jumlahDiskon;

		System.out.println("Menu\tPorsi\tHarga\tTotal");
		for (Item item : items) {
			System.out.println(item.menu + "\t" + item.porsiTotal + "\t" + item.hargaSatuan + "\t" + item.subtotal);
		}

		System.out.println("Total Pembayaran: " + totalPembayaran);

		scanner.close();
	}

	private static String getNamaMenu(String kode) {
		switch (kode.toUpperCase()) {
			case "NGS":
				return "Nasi Goreng Spesial";
			case "AP":
				return "Ayam Penyet";
			case "SA":
				return "Sate Ayam";
			case "BU":
				return "Bakso Urat";
			case "MAP":
				return "Mie Ayam Pangsit";
			case "GG":
				return "Gado Gado";
			case "SAM":
				return "Soto Ayam";
			case "RD":
				return "Rendang Daging";
			case "IB":
				return "Ikan Bakar";
			case "NUK":
				return "Nasi Uduk Komplit";
			default:
				return null;
		}
	}

	private static int getHargaMenu(String kode) {
		switch (kode.toUpperCase()) {
			case "NGS":
				return 15000;
			case "AP":
				return 20000;
			case "SA":
				return 25000;
			case "BU":
				return 18000;
			case "MAP":
				return 15000;
			case "GG":
				return 15000;
			case "SAM":
				return 17000;
			case "RD":
				return 25000;
			case "IB":
				return 35000;
			case "NUK":
				return 20000;
			default:
				return 0;
		}
	}

	private static int getDiskonPersen(int total) {
		if (total >= 500000) {
			return 25; // Hitam
		} else if (total >= 400000) {
			return 20; // Hijau
		} else if (total >= 300000) {
			return 15; // Merah
		} else if (total >= 200000) {
			return 10; // Kuning
		} else if (total >= 100000) {
			return 5;  // Biru
		} else {
			return 0;  // Tidak ada kupon
		}
	}
}
