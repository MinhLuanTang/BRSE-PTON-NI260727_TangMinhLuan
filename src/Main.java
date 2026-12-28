import business.DBConnection;
import business.ClinicAppointment;
import business.AppointmentDAO;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AppointmentDAO dao = new AppointmentDAO();
        while (true){
            System.out.println("========================================");
            System.out.println("      CLINIC APPOINTMENT MANAGEMENT     ");
            System.out.println("========================================");
            System.out.println("1. Danh sach tat ca lich hen kham");
            System.out.println("2. Them moi lich hen kham");
            System.out.println("3. Cap nhat thong tin lich hen kham");
            System.out.println("4. Xoa lich hen kham");
            System.out.println("5. Tim kiem lich hen kham theo ten benh nhan");
            System.out.println("6. Tim kiem lich hen kham theo ten bac si");
            System.out.println("7. Thoat");
            System.out.println("Nhap vao lua chon: ");
            int choice = Integer.parseInt(sc.nextLine().trim());
            switch (choice){
                case 1:
                    printList(dao.getAll());
                    break;
                case 2:
                    dao.insert(readAppointment(sc,false));
                    System.out.println("Them Thanh Cong.");
                    break;
                case 3:
                    System.out.println("Nhap vao ID cua lich hen can cap nhat!");
                    dao.update(readAppointment(sc,true));
                    System.out.println("Cap Nhat Thanh Cong");
                    break;
                case 4:
                    System.out.println("Nhap appointment_id muon xoa: ");
                    int delID = Integer.parseInt(sc.nextLine().trim());
                    boolean delLoop = true;
                    while(delLoop = true){
                        System.out.println("Ban co chac chan muon xoa? (Y/N)");
                        String delChoice = sc.nextLine().trim();
                        if(delChoice.equals("Y") || delChoice.equals("y")){
                            dao.delete(delID);
                            System.out.println("Xoa thanh cong");
                            delLoop = false;
                            break;
                        }else if (delChoice.equals("N") || delChoice.equals("n"))
                        {
                            System.out.println("Du lieu se khong bi xoa!");
                            delLoop=false;
                            break;
                        }else{
                            System.out.println("Vui long nhap Y hoac N (Y la xoa, N la khong xoa");
                        }
                    }




                    break;
                case 5:
                    System.out.println("Nhap ten benh nhan de tim lich hen: ");
                    printList(dao.findByPatientName(sc.nextLine().trim()));
                    break;
                case 6:
                    System.out.println("Nhap ten bac si de tim lich hen: ");
                    printList(dao.findByDoctorName(sc.nextLine().trim()));
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Nhap lua chon tu 1 den 7.");
            }
        }
    }
    private static void printList(List<ClinicAppointment> list){
        if(list.isEmpty()){
            System.out.println("Khong co du lieu de hien thi");
            return;
        }
        for(ClinicAppointment a :list){
            System.out.println(a);
        }
    }
    private static ClinicAppointment readAppointment(Scanner sc, boolean needId){
        int id = 0;
        if(needId){
            System.out.println("appointment_id: ");
            id = Integer.parseInt(sc.nextLine().trim());
        }
        System.out.println("patient_name: ");
        String patName = sc.nextLine().trim();
        System.out.println("doctor_name: ");
        String docName = sc.nextLine().trim();
        System.out.println("appointment_time (YYYY-MM-DD HH:mm): ");
        LocalDateTime appTime = LocalDateTime.parse(sc.nextLine().trim(),FMT);
        System.out.println("booking_date (YYYY-MM-DD HH:mm): ");
        LocalDateTime bookDate = LocalDateTime.parse(sc.nextLine().trim(),FMT);
        System.out.println("duration_minutes: ");
        int duration = Integer.parseInt(sc.nextLine().trim());
        System.out.println("status (Scheduled/ Completed/ Cancelled): ");
        String stt = sc.nextLine().trim();
        return new ClinicAppointment(id,patName,docName,appTime,bookDate,duration,stt);

    }
}