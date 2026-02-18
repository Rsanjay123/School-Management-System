package com.school.school_management.data;

import com.school.school_management.entity.Student;
import com.school.school_management.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class StudentDataSeeder implements CommandLineRunner {

  @Autowired
  private StudentRepository studentRepository;

  @Override
  public void run(String... args) throws Exception {
    if (studentRepository.count() == 0) {
      System.out.println("Seeding student data...");
      List<Student> students = createSampleStudents();
      studentRepository.saveAll(students);
      System.out.println("Successfully seeded " + students.size() + " students!");
    } else {
      System.out.println("Student data already exists. Skipping seed.");
    }
  }

  private List<Student> createSampleStudents() {
    List<Student> students = new ArrayList<>();

    // Add 100+ students
    students.add(new Student(null, "Sharma", "Aarav", "aarav.sharma@school.com", LocalDate.of(2010, 3, 15), "123 MG Road, Bangalore, Karnataka", "9876543210"));
    students.add(new Student(null, "Patel", "Aditi", "aditi.patel@school.com", LocalDate.of(2011, 5, 20), "456 Park Street, Mumbai, Maharashtra", "9876543211"));
    students.add(new Student(null, "Kumar", "Arjun", "arjun.kumar@school.com", LocalDate.of(2010, 7, 12), "789 Nehru Nagar, Delhi", "9876543212"));
    students.add(new Student(null, "Singh", "Ananya", "ananya.singh@school.com", LocalDate.of(2011, 9, 25), "321 Gandhi Road, Pune, Maharashtra", "9876543213"));
    students.add(new Student(null, "Gupta", "Rohan", "rohan.gupta@school.com", LocalDate.of(2010, 11, 8), "654 Indira Colony, Hyderabad, Telangana", "9876543214"));
    students.add(new Student(null, "Reddy", "Isha", "isha.reddy@school.com", LocalDate.of(2011, 1, 30), "987 Rajiv Nagar, Chennai, Tamil Nadu", "9876543215"));
    students.add(new Student(null, "Mehta", "Vikram", "vikram.mehta@school.com", LocalDate.of(2010, 4, 18), "147 Tagore Street, Kolkata, West Bengal", "9876543216"));
    students.add(new Student(null, "Joshi", "Priya", "priya.joshi@school.com", LocalDate.of(2011, 6, 22), "258 Swami Street, Ahmedabad, Gujarat", "9876543217"));
    students.add(new Student(null, "Malhotra", "Karan", "karan.malhotra@school.com", LocalDate.of(2010, 8, 14), "369 Vivekananda Road, Jaipur, Rajasthan", "9876543218"));
    students.add(new Student(null, "Agarwal", "Sneha", "sneha.agarwal@school.com", LocalDate.of(2011, 10, 5), "741 Gandhi Nagar, Lucknow, Uttar Pradesh", "9876543219"));
    students.add(new Student(null, "Verma", "Rahul", "rahul.verma@school.com", LocalDate.of(2010, 12, 28), "852 Nehru Street, Chandigarh", "9876543220"));
    students.add(new Student(null, "Nair", "Kavya", "kavya.nair@school.com", LocalDate.of(2011, 2, 10), "963 Patel Road, Surat, Gujarat", "9876543221"));
    students.add(new Student(null, "Iyer", "Dev", "dev.iyer@school.com", LocalDate.of(2010, 5, 3), "159 Ambedkar Nagar, Coimbatore, Tamil Nadu", "9876543222"));
    students.add(new Student(null, "Menon", "Anika", "anika.menon@school.com", LocalDate.of(2011, 7, 16), "357 Subhash Road, Nagpur, Maharashtra", "9876543223"));
    students.add(new Student(null, "Rao", "Yash", "yash.rao@school.com", LocalDate.of(2010, 9, 9), "468 Tilak Street, Visakhapatnam, Andhra Pradesh", "9876543224"));
    students.add(new Student(null, "Pillai", "Meera", "meera.pillai@school.com", LocalDate.of(2011, 11, 21), "579 Bose Nagar, Bhopal, Madhya Pradesh", "9876543225"));
    students.add(new Student(null, "Chopra", "Aryan", "aryan.chopra@school.com", LocalDate.of(2010, 1, 13), "680 Tagore Colony, Indore, Madhya Pradesh", "9876543226"));
    students.add(new Student(null, "Bansal", "Diya", "diya.bansal@school.com", LocalDate.of(2011, 3, 26), "791 Gandhi Avenue, Vadodara, Gujarat", "9876543227"));
    students.add(new Student(null, "Saxena", "Kabir", "kabir.saxena@school.com", LocalDate.of(2010, 6, 8), "802 Nehru Nagar, Patna, Bihar", "9876543228"));
    students.add(new Student(null, "Kapoor", "Riya", "riya.kapoor@school.com", LocalDate.of(2011, 8, 19), "913 Patel Street, Ludhiana, Punjab", "9876543229"));
    students.add(new Student(null, "Tiwari", "Aman", "aman.tiwari@school.com", LocalDate.of(2010, 10, 2), "124 Swami Road, Agra, Uttar Pradesh", "9876543230"));
    students.add(new Student(null, "Bhatia", "Zara", "zara.bhatia@school.com", LocalDate.of(2011, 12, 15), "235 Vivekananda Nagar, Varanasi, Uttar Pradesh", "9876543231"));
    students.add(new Student(null, "Seth", "Rishabh", "rishabh.seth@school.com", LocalDate.of(2010, 2, 27), "346 Tagore Street, Kanpur, Uttar Pradesh", "9876543232"));
    students.add(new Student(null, "Khanna", "Avni", "avni.khanna@school.com", LocalDate.of(2011, 5, 11), "457 Gandhi Colony, Amritsar, Punjab", "9876543233"));
    students.add(new Student(null, "Arora", "Vivaan", "vivaan.arora@school.com", LocalDate.of(2010, 7, 24), "568 Nehru Road, Raipur, Chhattisgarh", "9876543234"));
    students.add(new Student(null, "Dutta", "Myra", "myra.dutta@school.com", LocalDate.of(2011, 9, 6), "679 Patel Nagar, Bhubaneswar, Odisha", "9876543235"));
    students.add(new Student(null, "Bose", "Ishaan", "ishaan.bose@school.com", LocalDate.of(2010, 11, 18), "780 Swami Street, Guwahati, Assam", "9876543236"));
    students.add(new Student(null, "Mukherjee", "Aadhya", "aadhya.mukherjee@school.com", LocalDate.of(2011, 1, 31), "891 Vivekananda Road, Dehradun, Uttarakhand", "9876543237"));
    students.add(new Student(null, "Banerjee", "Shaurya", "shaurya.banerjee@school.com", LocalDate.of(2010, 4, 13), "902 Tagore Avenue, Ranchi, Jharkhand", "9876543238"));
    students.add(new Student(null, "Chatterjee", "Anvi", "anvi.chatterjee@school.com", LocalDate.of(2011, 6, 25), "103 Gandhi Nagar, Shimla, Himachal Pradesh", "9876543239"));
    students.add(new Student(null, "Ghosh", "Advik", "advik.ghosh@school.com", LocalDate.of(2010, 8, 7), "214 Nehru Colony, Srinagar, Jammu and Kashmir", "9876543240"));
    students.add(new Student(null, "Das", "Aarohi", "aarohi.das@school.com", LocalDate.of(2011, 10, 20), "325 Patel Road, Panaji, Goa", "9876543241"));
    students.add(new Student(null, "Sen", "Dhruv", "dhruv.sen@school.com", LocalDate.of(2010, 12, 2), "436 Swami Street, Port Blair, Andaman", "9876543242"));
    students.add(new Student(null, "Roy", "Ira", "ira.roy@school.com", LocalDate.of(2011, 2, 14), "547 Vivekananda Nagar, Gangtok, Sikkim", "9876543243"));
    students.add(new Student(null, "Basu", "Ayaan", "ayaan.basu@school.com", LocalDate.of(2010, 4, 27), "658 Tagore Road, Aizawl, Mizoram", "9876543244"));
    students.add(new Student(null, "Mitra", "Anaya", "anaya.mitra@school.com", LocalDate.of(2011, 7, 10), "769 Gandhi Street, Kohima, Nagaland", "9876543245"));
    students.add(new Student(null, "Sengupta", "Reyansh", "reyansh.sengupta@school.com", LocalDate.of(2010, 9, 22), "870 Nehru Nagar, Imphal, Manipur", "9876543246"));
    students.add(new Student(null, "Chakraborty", "Siya", "siya.chakraborty@school.com", LocalDate.of(2011, 11, 4), "981 Patel Colony, Shillong, Meghalaya", "9876543247"));
    students.add(new Student(null, "Ganguly", "Arnav", "arnav.ganguly@school.com", LocalDate.of(2010, 1, 16), "192 Swami Road, Itanagar, Arunachal Pradesh", "9876543248"));
    students.add(new Student(null, "Bhattacharya", "Aria", "aria.bhattacharya@school.com", LocalDate.of(2011, 3, 29), "203 Vivekananda Street, Thiruvananthapuram, Kerala", "9876543249"));
    students.add(new Student(null, "Dey", "Vihaan", "vihaan.dey@school.com", LocalDate.of(2010, 6, 11), "314 Tagore Nagar, Kochi, Kerala", "9876543250"));
    students.add(new Student(null, "Sarkar", "Saanvi", "saanvi.sarkar@school.com", LocalDate.of(2011, 8, 23), "425 Gandhi Avenue, Kozhikode, Kerala", "9876543251"));
    students.add(new Student(null, "Ray", "Atharv", "atharv.ray@school.com", LocalDate.of(2010, 10, 5), "536 Nehru Road, Thrissur, Kerala", "9876543252"));
    students.add(new Student(null, "Mandal", "Pihu", "pihu.mandal@school.com", LocalDate.of(2011, 12, 18), "647 Patel Street, Kollam, Kerala", "9876543253"));
    students.add(new Student(null, "Pal", "Ahaan", "ahaan.pal@school.com", LocalDate.of(2010, 2, 1), "758 Swami Colony, Alappuzha, Kerala", "9876543254"));
    students.add(new Student(null, "Biswas", "Anvi", "anvi.biswas@school.com", LocalDate.of(2011, 4, 14), "869 Vivekananda Nagar, Kannur, Kerala", "9876543255"));
    students.add(new Student(null, "Guha", "Rudra", "rudra.guha@school.com", LocalDate.of(2010, 6, 26), "970 Tagore Road, Kottayam, Kerala", "9876543256"));
    students.add(new Student(null, "Kar", "Aaradhya", "aaradhya.kar@school.com", LocalDate.of(2011, 9, 8), "181 Gandhi Street, Palakkad, Kerala", "9876543257"));
    students.add(new Student(null, "Nandi", "Krish", "krish.nandi@school.com", LocalDate.of(2010, 11, 21), "292 Nehru Nagar, Malappuram, Kerala", "9876543258"));
    students.add(new Student(null, "Lahiri", "Anya", "anya.lahiri@school.com", LocalDate.of(2011, 1, 3), "303 Patel Avenue, Pathanamthitta, Kerala", "9876543259"));
    students.add(new Student(null, "Mallick", "Aarush", "aarush.mallick@school.com", LocalDate.of(2010, 3, 16), "414 Swami Road, Wayanad, Kerala", "9876543260"));
    students.add(new Student(null, "Saha", "Ishita", "ishita.saha@school.com", LocalDate.of(2011, 5, 29), "525 Vivekananda Street, Kasargod, Kerala", "9876543261"));
    students.add(new Student(null, "Bhowmik", "Aryan", "aryan.bhowmik@school.com", LocalDate.of(2010, 7, 11), "636 Tagore Colony, Mysore, Karnataka", "9876543262"));
    students.add(new Student(null, "Chowdhury", "Avani", "avani.chowdhury@school.com", LocalDate.of(2011, 9, 24), "747 Gandhi Nagar, Mangalore, Karnataka", "9876543263"));
    students.add(new Student(null, "Mondal", "Reyaan", "reyaan.mondal@school.com", LocalDate.of(2010, 12, 6), "858 Nehru Road, Hubli, Karnataka", "9876543264"));
    students.add(new Student(null, "Barman", "Alisha", "alisha.barman@school.com", LocalDate.of(2011, 2, 19), "969 Patel Street, Belgaum, Karnataka", "9876543265"));
    students.add(new Student(null, "Deb", "Ved", "ved.deb@school.com", LocalDate.of(2010, 4, 2), "170 Swami Avenue, Gulbarga, Karnataka", "9876543266"));
    students.add(new Student(null, "Bhatt", "Anika", "anika.bhatt@school.com", LocalDate.of(2011, 6, 15), "281 Vivekananda Nagar, Davanagere, Karnataka", "9876543267"));
    students.add(new Student(null, "Sanyal", "Armaan", "armaan.sanyal@school.com", LocalDate.of(2010, 8, 28), "392 Tagore Road, Bellary, Karnataka", "9876543268"));
    students.add(new Student(null, "Bhowal", "Aanya", "aanya.bhowal@school.com", LocalDate.of(2011, 10, 10), "403 Gandhi Colony, Bijapur, Karnataka", "9876543269"));
    students.add(new Student(null, "Mazumdar", "Rian", "rian.mazumdar@school.com", LocalDate.of(2010, 12, 23), "514 Nehru Street, Shimoga, Karnataka", "9876543270"));
    students.add(new Student(null, "Barman", "Aarushi", "aarushi.barman@school.com", LocalDate.of(2011, 3, 6), "625 Patel Nagar, Tumkur, Karnataka", "9876543271"));
    students.add(new Student(null, "Biswas", "Aarav", "aarav.biswas@school.com", LocalDate.of(2010, 5, 19), "736 Swami Road, Raichur, Karnataka", "9876543272"));
    students.add(new Student(null, "Chakrabarti", "Anvi", "anvi.chakrabarti@school.com", LocalDate.of(2011, 7, 1), "847 Vivekananda Avenue, Bidar, Karnataka", "9876543273"));
    students.add(new Student(null, "Ghoshal", "Ayaan", "ayaan.ghoshal@school.com", LocalDate.of(2010, 9, 14), "958 Tagore Street, Hospet, Karnataka", "9876543274"));
    students.add(new Student(null, "Mukhopadhyay", "Ishani", "ishani.mukhopadhyay@school.com", LocalDate.of(2011, 11, 27), "169 Gandhi Nagar, Chitradurga, Karnataka", "9876543275"));
    students.add(new Student(null, "Bhattacharyya", "Rishit", "rishit.bhattacharyya@school.com", LocalDate.of(2010, 1, 9), "270 Nehru Colony, Hassan, Karnataka", "9876543276"));
    students.add(new Student(null, "Sengupta", "Aadhira", "aadhira.sengupta@school.com", LocalDate.of(2011, 3, 22), "381 Patel Road, Udupi, Karnataka", "9876543277"));
    students.add(new Student(null, "Chowdhury", "Advait", "advait.chowdhury@school.com", LocalDate.of(2010, 6, 4), "492 Swami Street, Kolar, Karnataka", "9876543278"));
    students.add(new Student(null, "Dutta", "Anika", "anika.dutta@school.com", LocalDate.of(2011, 8, 17), "503 Vivekananda Nagar, Chikkamagaluru, Karnataka", "9876543279"));
    students.add(new Student(null, "Mandal", "Aarav", "aarav.mandal@school.com", LocalDate.of(2010, 10, 30), "614 Tagore Avenue, Mandya, Karnataka", "9876543280"));
    students.add(new Student(null, "Pal", "Ishika", "ishika.pal@school.com", LocalDate.of(2011, 1, 12), "725 Gandhi Road, Bagalkot, Karnataka", "9876543281"));
    students.add(new Student(null, "Biswas", "Aryan", "aryan.biswas@school.com", LocalDate.of(2010, 3, 25), "836 Nehru Street, Gadag, Karnataka", "9876543282"));
    students.add(new Student(null, "Kar", "Avni", "avni.kar@school.com", LocalDate.of(2011, 5, 8), "947 Patel Nagar, Haveri, Karnataka", "9876543283"));
    students.add(new Student(null, "Lahiri", "Reyansh", "reyansh.lahiri@school.com", LocalDate.of(2010, 7, 21), "158 Swami Colony, Yadgir, Karnataka", "9876543284"));
    students.add(new Student(null, "Mallick", "Aarohi", "aarohi.mallick@school.com", LocalDate.of(2011, 9, 3), "269 Vivekananda Road, Chamarajanagar, Karnataka", "9876543285"));
    students.add(new Student(null, "Saha", "Dhruv", "dhruv.saha@school.com", LocalDate.of(2010, 11, 16), "370 Tagore Street, Kodagu, Karnataka", "9876543286"));
    students.add(new Student(null, "Bhowmik", "Anvi", "anvi.bhowmik@school.com", LocalDate.of(2011, 1, 28), "481 Gandhi Avenue, Koppal, Karnataka", "9876543287"));
    students.add(new Student(null, "Chowdhury", "Vihaan", "vihaan.chowdhury@school.com", LocalDate.of(2010, 4, 10), "592 Nehru Nagar, Vijayapura, Karnataka", "9876543288"));
    students.add(new Student(null, "Mondal", "Saanvi", "saanvi.mondal@school.com", LocalDate.of(2011, 6, 23), "603 Patel Road, Ballari, Karnataka", "9876543289"));
    students.add(new Student(null, "Barman", "Atharv", "atharv.barman@school.com", LocalDate.of(2010, 8, 5), "714 Swami Street, Kalaburagi, Karnataka", "9876543290"));
    students.add(new Student(null, "Deb", "Pihu", "pihu.deb@school.com", LocalDate.of(2011, 10, 18), "825 Vivekananda Nagar, Dharwad, Karnataka", "9876543291"));
    students.add(new Student(null, "Bhatt", "Ahaan", "ahaan.bhatt@school.com", LocalDate.of(2010, 12, 31), "936 Tagore Colony, Karwar, Karnataka", "9876543292"));
    students.add(new Student(null, "Sanyal", "Anvi", "anvi.sanyal@school.com", LocalDate.of(2011, 3, 13), "147 Gandhi Road, Madikeri, Karnataka", "9876543293"));
    students.add(new Student(null, "Bhowal", "Rudra", "rudra.bhowal@school.com", LocalDate.of(2010, 5, 26), "258 Nehru Avenue, Chikkaballapur, Karnataka", "9876543294"));
    students.add(new Student(null, "Mazumdar", "Aaradhya", "aaradhya.mazumdar@school.com", LocalDate.of(2011, 7, 8), "369 Patel Street, Ramanagara, Karnataka", "9876543295"));
    students.add(new Student(null, "Barman", "Krish", "krish.barman@school.com", LocalDate.of(2010, 9, 21), "470 Swami Nagar, Shivamogga, Karnataka", "9876543296"));
    students.add(new Student(null, "Biswas", "Anya", "anya.biswas@school.com", LocalDate.of(2011, 11, 3), "581 Vivekananda Road, Jamkhandi, Karnataka", "9876543297"));
    students.add(new Student(null, "Chakrabarti", "Aarush", "aarush.chakrabarti@school.com", LocalDate.of(2010, 1, 15), "692 Tagore Street, Mudhol, Karnataka", "9876543298"));
    students.add(new Student(null, "Ghoshal", "Ishita", "ishita.ghoshal@school.com", LocalDate.of(2011, 3, 28), "703 Gandhi Colony, Badami, Karnataka", "9876543299"));
    students.add(new Student(null, "Mukhopadhyay", "Aryan", "aryan.mukhopadhyay@school.com", LocalDate.of(2010, 6, 10), "814 Nehru Road, Aihole, Karnataka", "9876543300"));
    students.add(new Student(null, "Bhattacharyya", "Avani", "avani.bhattacharyya@school.com", LocalDate.of(2011, 8, 22), "925 Patel Avenue, Pattadakal, Karnataka", "9876543301"));
    students.add(new Student(null, "Sengupta", "Reyaan", "reyaan.sengupta@school.com", LocalDate.of(2010, 10, 4), "136 Swami Street, Hampi, Karnataka", "9876543302"));
    students.add(new Student(null, "Chowdhury", "Alisha", "alisha.chowdhury@school.com", LocalDate.of(2011, 12, 17), "247 Vivekananda Nagar, Gokarna, Karnataka", "9876543303"));
    students.add(new Student(null, "Mondal", "Ved", "ved.mondal@school.com", LocalDate.of(2010, 2, 29), "358 Tagore Road, Udupi, Karnataka", "9876543304"));
    students.add(new Student(null, "Barman", "Anika", "anika.barman@school.com", LocalDate.of(2011, 5, 12), "469 Gandhi Street, Murudeshwar, Karnataka", "9876543305"));

    return students;
  }
}