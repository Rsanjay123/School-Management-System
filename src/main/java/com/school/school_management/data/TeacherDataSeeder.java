package com.school.school_management.data;

import com.school.school_management.entity.Teacher;
import com.school.school_management.model.AdditionalResponsibilities;
import com.school.school_management.model.Subject;
import com.school.school_management.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class TeacherDataSeeder implements CommandLineRunner {

  @Autowired
  private TeacherRepository teacherRepository;

  @Override
  public void run(String... args) throws Exception {
    if (teacherRepository.count() == 0) {
      System.out.println("Seeding teacher data...");
      List<Teacher> teachers = createSampleTeachers();
      teacherRepository.saveAll(teachers);
      System.out.println("Successfully seeded " + teachers.size() + " teachers!");
    } else {
      System.out.println("Teacher data already exists. Skipping seed.");
    }
  }

  private List<Teacher> createSampleTeachers() {
    List<Teacher> teachers = new ArrayList<>();

    teachers.add(createTeacher("Rajesh", "Sharma", "rajesh.sharma@school.com", LocalDate.of(1978, 3, 15), "9876501001", "123 MG Road, Bangalore, Karnataka", 15, AdditionalResponsibilities.DEPARTMENT_HEAD, Subject.MATH, Subject.SCIENCE));
    teachers.add(createTeacher("Priya", "Patel", "priya.patel@school.com", LocalDate.of(1982, 5, 20), "9876501002", "456 Park Street, Mumbai, Maharashtra", 12, AdditionalResponsibilities.CLASS_TEACHER, Subject.ENGLISH, Subject.HISTORY));
    teachers.add(createTeacher("Arun", "Kumar", "arun.kumar@school.com", LocalDate.of(1975, 7, 12), "9876501003", "789 Nehru Nagar, Delhi", 18, AdditionalResponsibilities.DEPARTMENT_HEAD, Subject.MATH, Subject.SCIENCE));
    teachers.add(createTeacher("Anita", "Singh", "anita.singh@school.com", LocalDate.of(1985, 9, 25), "9876501004", "321 Gandhi Road, Pune, Maharashtra", 10, AdditionalResponsibilities.CLUB_ADVISOR, Subject.ART, Subject.MUSIC));
    teachers.add(createTeacher("Suresh", "Gupta", "suresh.gupta@school.com", LocalDate.of(1980, 11, 8), "9876501005", "654 Indira Colony, Hyderabad, Telangana", 14, AdditionalResponsibilities.COUNSELOR, Subject.SCIENCE, Subject.MATH));
    teachers.add(createTeacher("Lakshmi", "Reddy", "lakshmi.reddy@school.com", LocalDate.of(1983, 1, 30), "9876501006", "987 Rajiv Nagar, Chennai, Tamil Nadu", 11, AdditionalResponsibilities.CLASS_TEACHER, Subject.ENGLISH, Subject.FOREIGN_LANGUAGE));
    teachers.add(createTeacher("Vikram", "Mehta", "vikram.mehta@school.com", LocalDate.of(1976, 4, 18), "9876501007", "147 Tagore Street, Kolkata, West Bengal", 17, AdditionalResponsibilities.SPORTS_COACH, Subject.PHYSICAL_EDUCATION));
    teachers.add(createTeacher("Sunita", "Joshi", "sunita.joshi@school.com", LocalDate.of(1987, 6, 22), "9876501008", "258 Swami Street, Ahmedabad, Gujarat", 8, AdditionalResponsibilities.CLASS_TEACHER, Subject.MATH, Subject.COMPUTER_SCIENCE));
    teachers.add(createTeacher("Manoj", "Malhotra", "manoj.malhotra@school.com", LocalDate.of(1979, 8, 14), "9876501009", "369 Vivekananda Road, Jaipur, Rajasthan", 13, AdditionalResponsibilities.CLUB_ADVISOR, Subject.HISTORY, Subject.GEOGRAPHY));
    teachers.add(createTeacher("Neha", "Agarwal", "neha.agarwal@school.com", LocalDate.of(1984, 10, 5), "9876501010", "741 Gandhi Nagar, Lucknow, Uttar Pradesh", 9, AdditionalResponsibilities.CLASS_TEACHER, Subject.SCIENCE, Subject.ENGLISH));
    teachers.add(createTeacher("Ramesh", "Verma", "ramesh.verma@school.com", LocalDate.of(1977, 12, 28), "9876501011", "852 Nehru Street, Chandigarh", 16, AdditionalResponsibilities.DEPARTMENT_HEAD, Subject.MATH, Subject.SCIENCE));
    teachers.add(createTeacher("Kavita", "Nair", "kavita.nair@school.com", LocalDate.of(1986, 2, 10), "9876501012", "963 Patel Road, Surat, Gujarat", 7, AdditionalResponsibilities.CLASS_TEACHER, Subject.ART, Subject.MUSIC));
    teachers.add(createTeacher("Deepak", "Iyer", "deepak.iyer@school.com", LocalDate.of(1981, 5, 3), "9876501013", "159 Ambedkar Nagar, Coimbatore, Tamil Nadu", 12, AdditionalResponsibilities.OTHER, Subject.COMPUTER_SCIENCE, Subject.MATH));
    teachers.add(createTeacher("Pooja", "Menon", "pooja.menon@school.com", LocalDate.of(1988, 7, 16), "9876501014", "357 Subhash Road, Nagpur, Maharashtra", 6, AdditionalResponsibilities.CLASS_TEACHER, Subject.ENGLISH, Subject.HISTORY));
    teachers.add(createTeacher("Srinivas", "Rao", "srinivas.rao@school.com", LocalDate.of(1974, 9, 9), "9876501015", "468 Tilak Street, Visakhapatnam, Andhra Pradesh", 20, AdditionalResponsibilities.DEPARTMENT_HEAD, Subject.SCIENCE, Subject.MATH));
    teachers.add(createTeacher("Meenakshi", "Pillai", "meenakshi.pillai@school.com", LocalDate.of(1983, 11, 21), "9876501016", "579 Bose Nagar, Bhopal, Madhya Pradesh", 10, AdditionalResponsibilities.COUNSELOR, Subject.ENGLISH, Subject.HISTORY));
    teachers.add(createTeacher("Amit", "Chopra", "amit.chopra@school.com", LocalDate.of(1982, 1, 13), "9876501017", "680 Tagore Colony, Indore, Madhya Pradesh", 11, AdditionalResponsibilities.CLASS_TEACHER, Subject.GEOGRAPHY, Subject.HISTORY));
    teachers.add(createTeacher("Divya", "Bansal", "divya.bansal@school.com", LocalDate.of(1989, 3, 26), "9876501018", "791 Gandhi Avenue, Vadodara, Gujarat", 5, AdditionalResponsibilities.CLASS_TEACHER, Subject.MATH, Subject.SCIENCE));
    teachers.add(createTeacher("Sanjay", "Saxena", "sanjay.saxena@school.com", LocalDate.of(1978, 6, 8), "9876501019", "802 Nehru Nagar, Patna, Bihar", 15, AdditionalResponsibilities.SPORTS_COACH, Subject.PHYSICAL_EDUCATION, Subject.SCIENCE));
    teachers.add(createTeacher("Rekha", "Kapoor", "rekha.kapoor@school.com", LocalDate.of(1985, 8, 19), "9876501020", "913 Patel Street, Ludhiana, Punjab", 9, AdditionalResponsibilities.CLUB_ADVISOR, Subject.MUSIC, Subject.ART));
    teachers.add(createTeacher("Vijay", "Tiwari", "vijay.tiwari@school.com", LocalDate.of(1980, 10, 2), "9876501021", "124 Swami Road, Agra, Uttar Pradesh", 13, AdditionalResponsibilities.CLASS_TEACHER, Subject.MATH, Subject.COMPUTER_SCIENCE));
    teachers.add(createTeacher("Anjali", "Bhatia", "anjali.bhatia@school.com", LocalDate.of(1986, 12, 15), "9876501022", "235 Vivekananda Nagar, Varanasi, Uttar Pradesh", 7, AdditionalResponsibilities.CLASS_TEACHER, Subject.ENGLISH, Subject.FOREIGN_LANGUAGE));
    teachers.add(createTeacher("Rahul", "Seth", "rahul.seth@school.com", LocalDate.of(1976, 2, 27), "9876501023", "346 Tagore Street, Kanpur, Uttar Pradesh", 17, AdditionalResponsibilities.DEPARTMENT_HEAD, Subject.SCIENCE, Subject.MATH));
    teachers.add(createTeacher("Swati", "Khanna", "swati.khanna@school.com", LocalDate.of(1984, 5, 11), "9876501024", "457 Gandhi Colony, Amritsar, Punjab", 10, AdditionalResponsibilities.CLASS_TEACHER, Subject.HISTORY, Subject.GEOGRAPHY));
    teachers.add(createTeacher("Kiran", "Arora", "kiran.arora@school.com", LocalDate.of(1981, 7, 24), "9876501025", "568 Nehru Road, Raipur, Chhattisgarh", 12, AdditionalResponsibilities.OTHER, Subject.ART, Subject.MUSIC));
    teachers.add(createTeacher("Geeta", "Dutta", "geeta.dutta@school.com", LocalDate.of(1987, 9, 6), "9876501026", "679 Patel Nagar, Bhubaneswar, Odisha", 6, AdditionalResponsibilities.CLASS_TEACHER, Subject.ENGLISH, Subject.HISTORY));
    teachers.add(createTeacher("Prakash", "Bose", "prakash.bose@school.com", LocalDate.of(1979, 11, 18), "9876501027", "780 Swami Street, Guwahati, Assam", 14, AdditionalResponsibilities.CLUB_ADVISOR, Subject.SCIENCE, Subject.MATH));
    teachers.add(createTeacher("Sharmila", "Mukherjee", "sharmila.mukherjee@school.com", LocalDate.of(1983, 1, 31), "9876501028", "891 Vivekananda Road, Dehradun, Uttarakhand", 10, AdditionalResponsibilities.COUNSELOR, Subject.COMPUTER_SCIENCE, Subject.MATH));
    teachers.add(createTeacher("Subhash", "Banerjee", "subhash.banerjee@school.com", LocalDate.of(1977, 4, 13), "9876501029", "902 Tagore Avenue, Ranchi, Jharkhand", 16, AdditionalResponsibilities.DEPARTMENT_HEAD, Subject.MATH, Subject.SCIENCE));
    teachers.add(createTeacher("Mala", "Chatterjee", "mala.chatterjee@school.com", LocalDate.of(1988, 6, 25), "9876501030", "103 Gandhi Nagar, Shimla, Himachal Pradesh", 5, AdditionalResponsibilities.CLASS_TEACHER, Subject.ENGLISH, Subject.ART));
    teachers.add(createTeacher("Gopal", "Ghosh", "gopal.ghosh@school.com", LocalDate.of(1980, 8, 7), "9876501031", "214 Nehru Colony, Srinagar, Jammu and Kashmir", 13, AdditionalResponsibilities.CLASS_TEACHER, Subject.GEOGRAPHY, Subject.HISTORY));
    teachers.add(createTeacher("Indira", "Das", "indira.das@school.com", LocalDate.of(1985, 10, 20), "9876501032", "325 Patel Road, Panaji, Goa", 8, AdditionalResponsibilities.CLASS_TEACHER, Subject.MATH, Subject.SCIENCE));
    teachers.add(createTeacher("Harish", "Sen", "harish.sen@school.com", LocalDate.of(1978, 12, 2), "9876501033", "436 Swami Street, Port Blair, Andaman", 15, AdditionalResponsibilities.SPORTS_COACH, Subject.PHYSICAL_EDUCATION, Subject.SCIENCE));
    teachers.add(createTeacher("Bina", "Roy", "bina.roy@school.com", LocalDate.of(1982, 2, 14), "9876501034", "547 Vivekananda Nagar, Gangtok, Sikkim", 11, AdditionalResponsibilities.CLASS_TEACHER, Subject.MUSIC, Subject.ART));
    teachers.add(createTeacher("Naveen", "Basu", "naveen.basu@school.com", LocalDate.of(1986, 4, 27), "9876501035", "658 Tagore Road, Aizawl, Mizoram", 7, AdditionalResponsibilities.CLASS_TEACHER, Subject.ENGLISH, Subject.FOREIGN_LANGUAGE));
    teachers.add(createTeacher("Uma", "Mitra", "uma.mitra@school.com", LocalDate.of(1975, 7, 10), "9876501036", "769 Gandhi Street, Kohima, Nagaland", 19, AdditionalResponsibilities.DEPARTMENT_HEAD, Subject.SCIENCE, Subject.MATH));
    teachers.add(createTeacher("Ashok", "Sengupta", "ashok.sengupta@school.com", LocalDate.of(1984, 9, 22), "9876501037", "870 Nehru Nagar, Imphal, Manipur", 9, AdditionalResponsibilities.CLUB_ADVISOR, Subject.HISTORY, Subject.GEOGRAPHY));
    teachers.add(createTeacher("Chitra", "Chakraborty", "chitra.chakraborty@school.com", LocalDate.of(1989, 11, 4), "9876501038", "981 Patel Colony, Shillong, Meghalaya", 4, AdditionalResponsibilities.CLASS_TEACHER, Subject.MATH, Subject.COMPUTER_SCIENCE));
    teachers.add(createTeacher("Dinesh", "Ganguly", "dinesh.ganguly@school.com", LocalDate.of(1981, 1, 16), "9876501039", "192 Swami Road, Itanagar, Arunachal Pradesh", 12, AdditionalResponsibilities.CLASS_TEACHER, Subject.ENGLISH, Subject.ART));
    teachers.add(createTeacher("Rita", "Bhattacharya", "rita.bhattacharya@school.com", LocalDate.of(1983, 3, 29), "9876501040", "203 Vivekananda Street, Thiruvananthapuram, Kerala", 10, AdditionalResponsibilities.COUNSELOR, Subject.SCIENCE, Subject.MATH));
    teachers.add(createTeacher("Venkat", "Dey", "venkat.dey@school.com", LocalDate.of(1977, 6, 11), "9876501041", "314 Tagore Nagar, Kochi, Kerala", 16, AdditionalResponsibilities.DEPARTMENT_HEAD, Subject.MATH, Subject.SCIENCE));
    teachers.add(createTeacher("Latha", "Sarkar", "latha.sarkar@school.com", LocalDate.of(1986, 8, 23), "9876501042", "425 Gandhi Avenue, Kozhikode, Kerala", 7, AdditionalResponsibilities.CLASS_TEACHER, Subject.ENGLISH, Subject.HISTORY));
    teachers.add(createTeacher("Murugan", "Ray", "murugan.ray@school.com", LocalDate.of(1980, 10, 5), "9876501043", "536 Nehru Road, Thrissur, Kerala", 13, AdditionalResponsibilities.SPORTS_COACH, Subject.PHYSICAL_EDUCATION, Subject.SCIENCE));
    teachers.add(createTeacher("Vasundhara", "Mandal", "vasundhara.mandal@school.com", LocalDate.of(1987, 12, 18), "9876501044", "647 Patel Street, Kollam, Kerala", 6, AdditionalResponsibilities.CLASS_TEACHER, Subject.ART, Subject.MUSIC));
    teachers.add(createTeacher("Balakrishnan", "Pal", "balakrishnan.pal@school.com", LocalDate.of(1979, 2, 1), "9876501045", "758 Swami Colony, Alappuzha, Kerala", 14, AdditionalResponsibilities.CLASS_TEACHER, Subject.MATH, Subject.SCIENCE));
    teachers.add(createTeacher("Smita", "Biswas", "smita.biswas@school.com", LocalDate.of(1984, 4, 14), "9876501046", "869 Vivekananda Nagar, Kannur, Kerala", 9, AdditionalResponsibilities.OTHER, Subject.COMPUTER_SCIENCE, Subject.MATH));
    teachers.add(createTeacher("Raghavan", "Guha", "raghavan.guha@school.com", LocalDate.of(1976, 6, 26), "9876501047", "970 Tagore Road, Kottayam, Kerala", 18, AdditionalResponsibilities.DEPARTMENT_HEAD, Subject.SCIENCE, Subject.MATH));
    teachers.add(createTeacher("Kamala", "Kar", "kamala.kar@school.com", LocalDate.of(1988, 9, 8), "9876501048", "181 Gandhi Street, Palakkad, Kerala", 5, AdditionalResponsibilities.CLASS_TEACHER, Subject.ENGLISH, Subject.FOREIGN_LANGUAGE));
    teachers.add(createTeacher("Narayanan", "Nandi", "narayanan.nandi@school.com", LocalDate.of(1982, 11, 21), "9876501049", "292 Nehru Nagar, Malappuram, Kerala", 11, AdditionalResponsibilities.CLUB_ADVISOR, Subject.HISTORY, Subject.GEOGRAPHY));
    teachers.add(createTeacher("Preeti", "Lahiri", "preeti.lahiri@school.com", LocalDate.of(1985, 1, 3), "9876501050", "303 Patel Avenue, Pathanamthitta, Kerala", 8, AdditionalResponsibilities.CLASS_TEACHER, Subject.MATH, Subject.ART));
    teachers.add(createTeacher("Madhav", "Mallick", "madhav.mallick@school.com", LocalDate.of(1978, 3, 16), "9876501051", "414 Swami Road, Wayanad, Kerala", 15, AdditionalResponsibilities.CLASS_TEACHER, Subject.SCIENCE, Subject.ENGLISH));
    teachers.add(createTeacher("Sarojini", "Saha", "sarojini.saha@school.com", LocalDate.of(1983, 5, 29), "9876501052", "525 Vivekananda Street, Kasargod, Kerala", 10, AdditionalResponsibilities.COUNSELOR, Subject.MATH, Subject.SCIENCE));
    teachers.add(createTeacher("Ganesh", "Bhowmik", "ganesh.bhowmik@school.com", LocalDate.of(1980, 7, 11), "9876501053", "636 Tagore Colony, Mysore, Karnataka", 13, AdditionalResponsibilities.CLASS_TEACHER, Subject.COMPUTER_SCIENCE, Subject.MATH));
    teachers.add(createTeacher("Lalitha", "Chowdhury", "lalitha.chowdhury@school.com", LocalDate.of(1987, 9, 24), "9876501054", "747 Gandhi Nagar, Mangalore, Karnataka", 6, AdditionalResponsibilities.CLASS_TEACHER, Subject.ENGLISH, Subject.HISTORY));
    teachers.add(createTeacher("Venugopal", "Mondal", "venugopal.mondal@school.com", LocalDate.of(1975, 12, 6), "9876501055", "858 Nehru Road, Hubli, Karnataka", 20, AdditionalResponsibilities.DEPARTMENT_HEAD, Subject.MATH, Subject.SCIENCE));
    teachers.add(createTeacher("Vandana", "Barman", "vandana.barman@school.com", LocalDate.of(1986, 2, 19), "9876501056", "969 Patel Street, Belgaum, Karnataka", 7, AdditionalResponsibilities.CLASS_TEACHER, Subject.ART, Subject.MUSIC));
    teachers.add(createTeacher("Sridhar", "Deb", "sridhar.deb@school.com", LocalDate.of(1981, 4, 2), "9876501057", "170 Swami Avenue, Gulbarga, Karnataka", 12, AdditionalResponsibilities.SPORTS_COACH, Subject.PHYSICAL_EDUCATION, Subject.SCIENCE));
    teachers.add(createTeacher("Manjula", "Bhatt", "manjula.bhatt@school.com", LocalDate.of(1984, 6, 15), "9876501058", "281 Vivekananda Nagar, Davanagere, Karnataka", 9, AdditionalResponsibilities.CLASS_TEACHER, Subject.MATH, Subject.GEOGRAPHY));
    teachers.add(createTeacher("Chandrasekhar", "Sanyal", "chandrasekhar.sanyal@school.com", LocalDate.of(1979, 8, 28), "9876501059", "392 Tagore Road, Bellary, Karnataka", 14, AdditionalResponsibilities.CLUB_ADVISOR, Subject.HISTORY, Subject.ENGLISH));
    teachers.add(createTeacher("Kalyani", "Bhowal", "kalyani.bhowal@school.com", LocalDate.of(1988, 10, 10), "9876501060", "403 Gandhi Colony, Bijapur, Karnataka", 5, AdditionalResponsibilities.CLASS_TEACHER, Subject.SCIENCE, Subject.MATH));
    teachers.add(createTeacher("Raghu", "Mazumdar", "raghu.mazumdar@school.com", LocalDate.of(1982, 12, 23), "9876501061", "514 Nehru Street, Shimoga, Karnataka", 11, AdditionalResponsibilities.CLASS_TEACHER, Subject.ENGLISH, Subject.FOREIGN_LANGUAGE));
    teachers.add(createTeacher("Padma", "Barman", "padma.barman@school.com", LocalDate.of(1985, 3, 6), "9876501062", "625 Patel Nagar, Tumkur, Karnataka", 8, AdditionalResponsibilities.OTHER, Subject.MATH, Subject.COMPUTER_SCIENCE));
    teachers.add(createTeacher("Sundar", "Biswas", "sundar.biswas@school.com", LocalDate.of(1980, 5, 19), "9876501063", "736 Swami Road, Raichur, Karnataka", 13, AdditionalResponsibilities.CLASS_TEACHER, Subject.SCIENCE, Subject.MATH));
    teachers.add(createTeacher("Renuka", "Chakrabarti", "renuka.chakrabarti@school.com", LocalDate.of(1987, 7, 1), "9876501064", "847 Vivekananda Avenue, Bidar, Karnataka", 6, AdditionalResponsibilities.CLASS_TEACHER, Subject.ART, Subject.MUSIC));
    teachers.add(createTeacher("Krishnan", "Ghoshal", "krishnan.ghoshal@school.com", LocalDate.of(1976, 9, 14), "9876501065", "958 Tagore Street, Hospet, Karnataka", 18, AdditionalResponsibilities.DEPARTMENT_HEAD, Subject.MATH, Subject.SCIENCE));
    teachers.add(createTeacher("Shobha", "Mukhopadhyay", "shobha.mukhopadhyay@school.com", LocalDate.of(1983, 11, 27), "9876501066", "169 Gandhi Nagar, Chitradurga, Karnataka", 10, AdditionalResponsibilities.COUNSELOR, Subject.ENGLISH, Subject.HISTORY));
    teachers.add(createTeacher("Ravi", "Bhattacharyya", "ravi.bhattacharyya@school.com", LocalDate.of(1981, 1, 9), "9876501067", "270 Nehru Colony, Hassan, Karnataka", 12, AdditionalResponsibilities.CLASS_TEACHER, Subject.GEOGRAPHY, Subject.HISTORY));
    teachers.add(createTeacher("Parvati", "Sengupta", "parvati.sengupta@school.com", LocalDate.of(1986, 3, 22), "9876501068", "381 Patel Road, Udupi, Karnataka", 7, AdditionalResponsibilities.CLASS_TEACHER, Subject.MATH, Subject.SCIENCE));
    teachers.add(createTeacher("Mohan", "Chowdhury", "mohan.chowdhury@school.com", LocalDate.of(1978, 6, 4), "9876501069", "492 Swami Street, Kolar, Karnataka", 15, AdditionalResponsibilities.SPORTS_COACH, Subject.PHYSICAL_EDUCATION, Subject.SCIENCE));
    teachers.add(createTeacher("Hema", "Mondal", "hema.mondal@school.com", LocalDate.of(1984, 8, 17), "9876501070", "503 Vivekananda Nagar, Chikkamagaluru, Karnataka", 9, AdditionalResponsibilities.CLASS_TEACHER, Subject.MUSIC, Subject.ART));
    teachers.add(createTeacher("Sekhar", "Barman", "sekar.barman@school.com", LocalDate.of(1989, 10, 30), "9876501071", "614 Tagore Avenue, Mandya, Karnataka", 4, AdditionalResponsibilities.CLASS_TEACHER, Subject.ENGLISH, Subject.MATH));
    teachers.add(createTeacher("Jayashree", "Pal", "jayashree.pal@school.com", LocalDate.of(1982, 1, 12), "9876501072", "725 Gandhi Road, Bagalkot, Karnataka", 11, AdditionalResponsibilities.CLUB_ADVISOR, Subject.SCIENCE, Subject.HISTORY));
    teachers.add(createTeacher("Anil", "Biswas", "anil.biswas@school.com", LocalDate.of(1987, 3, 25), "9876501073", "836 Nehru Street, Gadag, Karnataka", 6, AdditionalResponsibilities.CLASS_TEACHER, Subject.MATH, Subject.COMPUTER_SCIENCE));
    teachers.add(createTeacher("Sudha", "Kar", "sudha.kar@school.com", LocalDate.of(1980, 5, 8), "9876501074", "947 Patel Nagar, Haveri, Karnataka", 13, AdditionalResponsibilities.CLASS_TEACHER, Subject.ENGLISH, Subject.FOREIGN_LANGUAGE));
    teachers.add(createTeacher("Venkatesh", "Lahiri", "venkatesh.lahiri@school.com", LocalDate.of(1977, 7, 21), "9876501075", "158 Swami Colony, Yadgir, Karnataka", 16, AdditionalResponsibilities.DEPARTMENT_HEAD, Subject.SCIENCE, Subject.MATH));
    teachers.add(createTeacher("Usha", "Mallick", "usha.mallick@school.com", LocalDate.of(1985, 9, 3), "9876501076", "269 Vivekananda Road, Chamarajanagar, Karnataka", 8, AdditionalResponsibilities.CLASS_TEACHER, Subject.HISTORY, Subject.GEOGRAPHY));
    teachers.add(createTeacher("Govind", "Saha", "govind.saha@school.com", LocalDate.of(1983, 11, 16), "9876501077", "370 Tagore Street, Kodagu, Karnataka", 10, AdditionalResponsibilities.OTHER, Subject.MATH, Subject.ART));
    teachers.add(createTeacher("Radhika", "Bhowmik", "radhika.bhowmik@school.com", LocalDate.of(1988, 1, 28), "9876501078", "481 Gandhi Avenue, Koppal, Karnataka", 5, AdditionalResponsibilities.CLASS_TEACHER, Subject.ENGLISH, Subject.MUSIC));
    teachers.add(createTeacher("Suresh", "Chowdhury", "suresh.chowdhury2@school.com", LocalDate.of(1981, 4, 10), "9876501079", "592 Nehru Nagar, Vijayapura, Karnataka", 12, AdditionalResponsibilities.CLASS_TEACHER, Subject.SCIENCE, Subject.MATH));
    teachers.add(createTeacher("Lakshmi", "Mondal", "lakshmi.mondal@school.com", LocalDate.of(1986, 6, 23), "9876501080", "603 Patel Road, Ballari, Karnataka", 7, AdditionalResponsibilities.COUNSELOR, Subject.MATH, Subject.SCIENCE));
    teachers.add(createTeacher("Rajan", "Barman", "rajan.barman@school.com", LocalDate.of(1979, 8, 5), "9876501081", "714 Swami Street, Kalaburagi, Karnataka", 14, AdditionalResponsibilities.CLASS_TEACHER, Subject.COMPUTER_SCIENCE, Subject.MATH));
    teachers.add(createTeacher("Shanti", "Deb", "shanti.deb@school.com", LocalDate.of(1984, 10, 18), "9876501082", "825 Vivekananda Nagar, Dharwad, Karnataka", 9, AdditionalResponsibilities.CLASS_TEACHER, Subject.ENGLISH, Subject.HISTORY));
    teachers.add(createTeacher("Pradeep", "Bhatt", "pradeep.bhatt@school.com", LocalDate.of(1982, 12, 31), "9876501083", "936 Tagore Colony, Karwar, Karnataka", 11, AdditionalResponsibilities.SPORTS_COACH, Subject.PHYSICAL_EDUCATION, Subject.SCIENCE));
    teachers.add(createTeacher("Kavitha", "Sanyal", "kavitha.sanyal@school.com", LocalDate.of(1987, 3, 13), "9876501084", "147 Gandhi Road, Madikeri, Karnataka", 6, AdditionalResponsibilities.CLASS_TEACHER, Subject.MATH, Subject.GEOGRAPHY));
    teachers.add(createTeacher("Mahesh", "Bhowal", "mahesh.bhowal@school.com", LocalDate.of(1980, 5, 26), "9876501085", "258 Nehru Avenue, Chikkaballapur, Karnataka", 13, AdditionalResponsibilities.CLASS_TEACHER, Subject.SCIENCE, Subject.MATH));
    teachers.add(createTeacher("Vijaya", "Mazumdar", "vijaya.mazumdar@school.com", LocalDate.of(1985, 7, 8), "9876501086", "369 Patel Street, Ramanagara, Karnataka", 8, AdditionalResponsibilities.CLASS_TEACHER, Subject.ENGLISH, Subject.ART));
    teachers.add(createTeacher("Ramesh", "Barman", "ramesh.barman@school.com", LocalDate.of(1983, 9, 21), "9876501087", "470 Swami Nagar, Shivamogga, Karnataka", 10, AdditionalResponsibilities.CLUB_ADVISOR, Subject.HISTORY, Subject.GEOGRAPHY));
    teachers.add(createTeacher("Anita", "Biswas", "anita.biswas@school.com", LocalDate.of(1988, 11, 3), "9876501088", "581 Vivekananda Road, Jamkhandi, Karnataka", 5, AdditionalResponsibilities.CLASS_TEACHER, Subject.MATH, Subject.MUSIC));
    teachers.add(createTeacher("Satyendra", "Chakrabarti", "satyendra.chakrabarti@school.com", LocalDate.of(1981, 1, 15), "9876501089", "692 Tagore Street, Mudhol, Karnataka", 12, AdditionalResponsibilities.CLASS_TEACHER, Subject.SCIENCE, Subject.ENGLISH));
    teachers.add(createTeacher("Nirmala", "Ghoshal", "nirmala.ghoshal@school.com", LocalDate.of(1986, 3, 28), "9876501090", "703 Gandhi Colony, Badami, Karnataka", 7, AdditionalResponsibilities.CLASS_TEACHER, Subject.MATH, Subject.COMPUTER_SCIENCE));
    teachers.add(createTeacher("Ravi", "Mukhopadhyay", "ravi.mukhopadhyay@school.com", LocalDate.of(1982, 6, 10), "9876501091", "814 Nehru Road, Aihole, Karnataka", 11, AdditionalResponsibilities.DEPARTMENT_HEAD, Subject.ENGLISH, Subject.FOREIGN_LANGUAGE));
    teachers.add(createTeacher("Sarla", "Bhattacharyya", "sarla.bhattacharyya@school.com", LocalDate.of(1987, 8, 22), "9876501092", "925 Patel Avenue, Pattadakal, Karnataka", 6, AdditionalResponsibilities.CLASS_TEACHER, Subject.SCIENCE, Subject.MATH));
    teachers.add(createTeacher("Kishore", "Sengupta", "kishore.sengupta@school.com", LocalDate.of(1979, 10, 4), "9876501093", "136 Swami Street, Hampi, Karnataka", 15, AdditionalResponsibilities.SPORTS_COACH, Subject.PHYSICAL_EDUCATION, Subject.SCIENCE));
    teachers.add(createTeacher("Meera", "Chowdhury", "meera.chowdhury@school.com", LocalDate.of(1984, 12, 17), "9876501094", "247 Vivekananda Nagar, Gokarna, Karnataka", 9, AdditionalResponsibilities.CLASS_TEACHER, Subject.MATH, Subject.HISTORY));
    teachers.add(createTeacher("Bharat", "Mondal", "bharat.mondal@school.com", LocalDate.of(1981, 2, 28), "9876501095", "358 Tagore Road, Udupi, Karnataka", 12, AdditionalResponsibilities.CLASS_TEACHER, Subject.ART, Subject.MUSIC));
    teachers.add(createTeacher("Pushpa", "Barman", "pushpa.barman@school.com", LocalDate.of(1986, 5, 12), "9876501096", "469 Gandhi Street, Murudeshwar, Karnataka", 7, AdditionalResponsibilities.OTHER, Subject.ENGLISH, Subject.GEOGRAPHY));
    teachers.add(createTeacher("Nagesh", "Biswas", "nagesh.biswas@school.com", LocalDate.of(1983, 7, 25), "9876501097", "580 Nehru Nagar, Dharwad, Karnataka", 10, AdditionalResponsibilities.CLASS_TEACHER, Subject.MATH, Subject.SCIENCE));
    teachers.add(createTeacher("Shakuntala", "Chakrabarti", "shakuntala.chakrabarti@school.com", LocalDate.of(1988, 9, 7), "9876501098", "691 Patel Road, Belur, Karnataka", 5, AdditionalResponsibilities.CLASS_TEACHER, Subject.COMPUTER_SCIENCE, Subject.MATH));
    teachers.add(createTeacher("Ramesh", "Ghoshal", "ramesh.ghoshal@school.com", LocalDate.of(1980, 11, 20), "9876501099", "802 Swami Street, Halebidu, Karnataka", 13, AdditionalResponsibilities.COUNSELOR, Subject.ENGLISH, Subject.HISTORY));
    teachers.add(createTeacher("Vasantha", "Mukhopadhyay", "vasantha.mukhopadhyay@school.com", LocalDate.of(1985, 1, 2), "9876501100", "913 Vivekananda Avenue, Srirangapatna, Karnataka", 8, AdditionalResponsibilities.CLASS_TEACHER, Subject.SCIENCE, Subject.MATH));

    return teachers;
  }

  private Teacher createTeacher(String firstName, String lastName, String email, LocalDate dateOfBirth,
                                String phoneNumber, String address, int yearsOfExperience,
                                AdditionalResponsibilities additionalResponsibilities, Subject... subjects) {
    Teacher teacher = new Teacher();
    teacher.setFirstName(firstName);
    teacher.setLastName(lastName);
    teacher.setEmail(email);
    teacher.setDateOfBirth(dateOfBirth);
    teacher.setPhoneNumber(phoneNumber);
    teacher.setAddress(address);
    teacher.setYearsOfExperience(yearsOfExperience);
    teacher.setAdditionalResponsibilities(additionalResponsibilities);
    teacher.setSubject(Arrays.asList(subjects));
    return teacher;
  }
}
