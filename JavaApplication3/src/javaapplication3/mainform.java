/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package javaapplication3;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.Timer;
import javax.swing.JOptionPane;
import java.awt.Color;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.awt.BorderLayout;
import java.awt.Graphics;
import javax.swing.JTabbedPane;
import javax.swing.plaf.basic.BasicTabbedPaneUI;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;
/**
 *
 * @author landi
 */
public class mainform extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(mainform.class.getName());
    int logAttempts = 0;
    int loguser;
    int quizitem = 0;
    int score = 0;
    
    String name;
    String userinput;
     String questionNumber = "o";
    String correctAnswer = "";
    boolean item = false;
    
    Timer quizTimer;
    int timeleft = 10;
    
    public mainform() {
        initComponents();
        setExtendedState(mainform.MAXIMIZED_BOTH);

          //add date time 
        showDateTime();
        //remove tabpane header
        Credits.setTabLayoutPolicy(JTabbedPane.SCROLL_TAB_LAYOUT);
        Credits.setUI(new BasicTabbedPaneUI() {
        @Override
        protected void paintTabArea(Graphics g, int tabPlacement, int selectedIndex) {
    }
    });

        loadCharts();
    }

    private void showDateTime() {
    Timer timer = new Timer(1000, e -> {
        SimpleDateFormat sdf = new SimpleDateFormat("MMMM dd, yyyy | hh:mm:ss a");
        datelbl3.setText(sdf.format(new Date()));
        datelbl1.setText(sdf.format(new Date()));
        datelbl2.setText(sdf.format(new Date()));
    });
    timer.start();
}
    private boolean isValidPassword(String password) {
    return password.matches(
        "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,}$"
    );
}
     void logattemp(int loginAttempts)
    {   
        attemptlbl.setText("Attempt: " + logAttempts +"/3");
        if (logAttempts >= 3) {
            JOptionPane.showMessageDialog(this,
                 "Too many failed attempts. Program will close.",
                 "Access Denied",
                  JOptionPane.ERROR_MESSAGE);
         System.exit(0);
        }
    }
     void quizItems(int quizitem){
        //clear selection before proceed
         buttonGroup1.clearSelection();
         startTimer();
         switch (quizitem) {

        case 0 -> {
            Questionlbl.setText("Q1. What part of the plant is responsible for photosynthesis?");
            A1btn.setText("Root");
            A2btn.setText("Stem");
            A3btn.setText("Leaf");
            A4btn.setText("Flower");
            correctAnswer = "Leaf";
        }
        
        case 1 -> {
            Questionlbl.setText("Q2. Which gas do humans need to breathe to survive?");
            A1btn.setText("Carbon dioxide");
            A2btn.setText("Nitrogen");
            A3btn.setText("Oxygen");
            A4btn.setText("Hydrogen");
            correctAnswer = "Oxygen";
        }

        case 2 -> {
            Questionlbl.setText("Q3. What force pulls objects toward the Earth?");
            A1btn.setText("Magnetism");
            A2btn.setText("Friction");
            A3btn.setText("Gravity");
            A4btn.setText("Electricity");
            correctAnswer = "Gravity";
        }

        case 3 -> {
            Questionlbl.setText("Q4. Which planet is known as the Red Planet?");
            A1btn.setText("Venus");
            A2btn.setText("Mars");
            A3btn.setText("Jupiter");
            A4btn.setText("Saturn");
            correctAnswer = "Mars";
        }

        case 4 -> {
            Questionlbl.setText("Q5. What organ pumps blood throughout the body?");
            A1btn.setText("Brain");
            A2btn.setText("Lungs");
            A3btn.setText("Liver");
            A4btn.setText("Heart");
            correctAnswer = "Heart";
        }

        case 5 -> {
            Questionlbl.setText("Q6. What state of matter has a definite shape and volume?");
            A1btn.setText("Solid");
            A2btn.setText("Liquid");
            A3btn.setText("Gas");
            A4btn.setText("Plasma");
            correctAnswer = "Solid";
        }

        case 6 -> {
            Questionlbl.setText("Q7. Which part of the body controls thinking and actions?");
            A1btn.setText("Heart");
            A2btn.setText("Brain");
            A3btn.setText("Lungs");
            A4btn.setText("Stomach");
            correctAnswer = "Brain";
        }

        case 7 -> {
            Questionlbl.setText("Q8. What is the main source of energy for life on Earth?");
            A1btn.setText("Wind");
            A2btn.setText("Water");
            A3btn.setText("Sun");
            A4btn.setText("Moon");
            correctAnswer = "Sun";
        }

        case 8 -> {
            Questionlbl.setText("Q9. Which animal is a mammal?");
            A1btn.setText("Frog");
            A2btn.setText("Snake");
            A3btn.setText("Whale");
            A4btn.setText("Eagle");
            correctAnswer = "Whale";
        }

        case 9 -> {
            Questionlbl.setText("Q10. What do you call animals that eat only plants?");
            A1btn.setText("Carnivores");
            A2btn.setText("Omnivores");
            A3btn.setText("Herbivores");
            A4btn.setText("Scavengers");
            correctAnswer = "Herbivores";
        }

        case 10 -> {
            Questionlbl.setText("Q11. Which organ helps humans breathe?");
            A1btn.setText("Heart");
            A2btn.setText("Kidneys");
            A3btn.setText("Lungs");
            A4btn.setText("Brain");
            correctAnswer = "Lungs";
        }

        case 11 -> {
            Questionlbl.setText("Q12. What is the chemical formula of water?");
            A1btn.setText("CO2");
            A2btn.setText("O2");
            A3btn.setText("H2O");
            A4btn.setText("NaCl");
            correctAnswer = "H2O";
        }

        case 12 -> {
            Questionlbl.setText("Q13. Which sense organ is used for hearing?");
            A1btn.setText("Eye");
            A2btn.setText("Nose");
            A3btn.setText("Ear");
            A4btn.setText("Tongue");
            correctAnswer = "Ear";
        }

        case 13 -> {
            Questionlbl.setText("Q14. What type of energy is produced by moving objects?");
            A1btn.setText("Potential Energy");
            A2btn.setText("Heat Energy");
            A3btn.setText("Light Energy");
            A4btn.setText("Kinetic Energy");
            correctAnswer = "Kinetic Energy";
        }

        case 14 -> {
            Questionlbl.setText("Q15. Which layer of the Earth is the hottest?");
            A1btn.setText("Crust");
            A2btn.setText("Mantle");
            A3btn.setText("Inner Core");
            A4btn.setText("Outer Core");
            correctAnswer = "Inner Core";
        }

        case 15 -> {
            Questionlbl.setText("Q16. What gas do plants release during photosynthesis?");
            A1btn.setText("Oxygen");
            A2btn.setText("Nitrogen");
            A3btn.setText("Carbon Dioxide");
            A4btn.setText("Hydrogen");
            correctAnswer = "Oxygen";
        }

        case 16 -> {
            Questionlbl.setText("Q17. Which tool is used to measure temperature?");
            A1btn.setText("Barometer");
            A2btn.setText("Thermometer");
            A3btn.setText("Stopwatch");
            A4btn.setText("Ruler");
            correctAnswer = "Thermometer";
        }
}
     }
      //change color to red and green reulst tab
    void Items(int quizitem){
         switch (quizitem) {

        case 0 -> {
         if(item == true){
             q1.setBackground(Color.green);
         }else{
            q1.setBackground(Color.red);
         }
        }

        case 1 -> {
                 if(item == true){
             q2.setBackground(Color.green);
         }else{
            q2.setBackground(Color.red);
         }
        }

        case 2 -> {
                   if(item == true){
             q3.setBackground(Color.green);
         }else{
            q3.setBackground(Color.red);
         }
        }

        case 3 -> {
                   if(item == true){
             q4.setBackground(Color.green);
         }else{
            q4.setBackground(Color.red);
         }
        }

        case 4 -> {
                  if(item == true){
             q5.setBackground(Color.green);
         }else{
            q5.setBackground(Color.red);
         }
        }

        case 5 -> {
                   if(item == true){
             q6.setBackground(Color.green);
         }else{
            q6.setBackground(Color.red);
         }
        }

        case 6 -> {
                   if(item == true){
             q7.setBackground(Color.green);
         }else{
            q7.setBackground(Color.red);
         }
        }

        case 7 -> {
                   if(item == true){
             q8.setBackground(Color.green);
         }else{
            q8.setBackground(Color.red);
         }
        }

        case 8 -> {
                  if(item == true){
             q9.setBackground(Color.green);
         }else{
            q9.setBackground(Color.red);
         }
        }

        case 9 -> {
                  if(item == true){
             q10.setBackground(Color.green);
         }else{
            q10.setBackground(Color.red);
         }
        }

        case 10 -> {
                   if(item == true){
             q11.setBackground(Color.green);
         }else{
            q11.setBackground(Color.red);
         }
        }

        case 11 -> {
                  if(item == true){
             q12.setBackground(Color.green);
         }else{
            q12.setBackground(Color.red);
         }
        }

        case 12 -> {
                  if(item == true){
             q13.setBackground(Color.green);
         }else{
            q13.setBackground(Color.red);
         }
        }

        case 13 -> {
                   if(item == true){
             q14.setBackground(Color.green);
         }else{
            q14.setBackground(Color.red);
         }
        }

        case 14 -> {
                    if(item == true){
             q15.setBackground(Color.green);
         }else{
            q15.setBackground(Color.red);
         }
        }

        case 15 -> {
                  if(item == true){
             q16.setBackground(Color.green);
         }else{
            q16.setBackground(Color.red);
         }
        }

        case 16 -> {
                   if(item == true){
             q17.setBackground(Color.green);
         }else{
            q17.setBackground(Color.red);
         }
        }
       }
     }
    ///saved record
    void savedRecord(String name, int score){
         try {
             try (FileWriter writer = new FileWriter("quiz_records.txt", true) // append = true
             ) {
                 DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
                 String date = dtf.format(LocalDateTime.now());
                 String recommendation;
                 if(score > 17 ){
                     recommendation ="Excellent Work! you have Mastered the Topic!";
                 }
                 else if(score < 17 && score >= 10){
                     recommendation ="GreatWork! you almost Master the Topic keep up!";
                 }
                 else if(score < 10 && score >= 8){
                     recommendation ="FairWork! Keep up and review more about the topic!";
                 }
                 else{
                     recommendation ="Poor job! work harder to keep up with the topic!";
                 }
                 
                 writer.write("___________________________________________________________________\nName: " + name +
                         "\nScore: " + score + "/17 " +
                            "\nFeedBack: " + recommendation +
                                 "\nDate: " + date + "\n");
             }

        } catch (IOException e) {
        }
    }
    //load records
    void loadRecords() {
        recordArea.setText(""); // clear first

        try {
            try (BufferedReader reader = new BufferedReader(
                    new FileReader("quiz_records.txt"))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    recordArea.append(line + "\n");
                }
            }

        } catch (IOException e) {
            recordArea.setText("No records found.");
        }
    }
    void nextQuestion() {
    quizitem++;

    if (quizitem < 17) {
        quizItems(quizitem);
        startTimer();
    } else {
        quizTimer.stop();
        loadRecords();
        resultlbl.setText(score +"/17");
        //feedback
           if(score >= 17){
               feedbacklbl.setForeground(Color.green);
               feedbacklbl.setText("EXCELLENT JOB!");
           }            
           else if(score < 17 && score >= 10){
               feedbacklbl.setForeground(Color.yellow);
               feedbacklbl.setText("VERYGOOD WORK!");
           }
           else if(score < 10 && score >= 8){
               feedbacklbl.setForeground(Color.yellow);
               feedbacklbl.setText("FAIRWORK KEEP UP!");
           }
           else
           {
              feedbacklbl.setForeground(Color.red);
              feedbacklbl.setText("POOR STUDY HARDER!"); 
           }
        Credits.setSelectedIndex(4);//moves to quiz
    }
}
    void clearRecords() {
    try (FileWriter writer = new FileWriter("quiz_records.txt")) {
        writer.write(""); // overwrite file with empty content
    } catch (IOException e) {
        e.printStackTrace();
    }
    }

    void startTimer(){
        timeleft = 10;
        timerlbl.setText(String.valueOf(timeleft));
        
        if(quizTimer !=null){
            quizTimer.stop();
        }
        quizTimer = new Timer(1000, e ->{
            timeleft--;
            timerlbl.setText(String.valueOf(timeleft));
            
            if(timeleft <= 0){
                quizTimer.stop();
                nextQuestion();
            }
        });
        quizTimer.start();
    }
    private void loadCharts() {

    // 1. Patients per Disease (BAR)
    DefaultCategoryDataset diseaseDataset = new DefaultCategoryDataset();
    diseaseDataset.addValue(40, "Patients", "Flu");
    diseaseDataset.addValue(25, "Patients", "COVID-19");
    diseaseDataset.addValue(15, "Patients", "Dengue");
    diseaseDataset.addValue(20, "Patients", "Pneumonia");

    JFreeChart diseaseChart = ChartFactory.createBarChart(
            "Patients per Disease", "Disease", "Patients", diseaseDataset);

    mainChartPanel.add(new ChartPanel(diseaseChart));

    // 2. Patients per Age Group (BAR)
    DefaultCategoryDataset ageDataset = new DefaultCategoryDataset();
    ageDataset.addValue(20, "Patients", "0-18");
    ageDataset.addValue(35, "Patients", "19-35");
    ageDataset.addValue(30, "Patients", "36-60");
    ageDataset.addValue(15, "Patients", "60+");

    JFreeChart ageChart = ChartFactory.createBarChart(
            "Patients per Age Group", "Age", "Patients", ageDataset);

    mainChartPanel.add(new ChartPanel(ageChart));

    // 3. Monthly Patients (BAR)
    DefaultCategoryDataset monthDataset = new DefaultCategoryDataset();
    monthDataset.addValue(50, "Patients", "Jan");
    monthDataset.addValue(60, "Patients", "Feb");
    monthDataset.addValue(45, "Patients", "Mar");
    monthDataset.addValue(70, "Patients", "Apr");

    JFreeChart monthChart = ChartFactory.createBarChart(
            "Monthly Patients", "Month", "Patients", monthDataset);

    mainChartPanel.add(new ChartPanel(monthChart));

    // 4. Gender Distribution (PIE)
    DefaultPieDataset genderDataset = new DefaultPieDataset();
    genderDataset.setValue("Male", 55);
    genderDataset.setValue("Female", 45);

    JFreeChart genderChart = ChartFactory.createPieChart(
            "Gender Distribution", genderDataset, true, true, false);

    mainChartPanel.add(new ChartPanel(genderChart));

    // 5. Disease Distribution (PIE)
    DefaultPieDataset diseasePie = new DefaultPieDataset();
    diseasePie.setValue("Flu", 40);
    diseasePie.setValue("COVID-19", 25);
    diseasePie.setValue("Dengue", 15);
    diseasePie.setValue("Others", 20);

    JFreeChart diseasePieChart = ChartFactory.createPieChart(
            "Disease Distribution", diseasePie, true, true, false);

    mainChartPanel.add(new ChartPanel(diseasePieChart));

    // 6. Admission Type (PIE)
    DefaultPieDataset admissionDataset = new DefaultPieDataset();
    admissionDataset.setValue("Walk-in", 60);
    admissionDataset.setValue("Emergency", 40);

    JFreeChart admissionChart = ChartFactory.createPieChart(
            "Admission Type", admissionDataset, true, true, false);

    mainChartPanel.add(new ChartPanel(admissionChart));

    // 7. Recovery Status (BAR)
    DefaultCategoryDataset recoveryDataset = new DefaultCategoryDataset();
    recoveryDataset.addValue(70, "Patients", "Recovered");
    recoveryDataset.addValue(20, "Patients", "Under Treatment");
    recoveryDataset.addValue(10, "Patients", "Critical");

    JFreeChart recoveryChart = ChartFactory.createBarChart(
            "Recovery Status", "Status", "Patients", recoveryDataset);

    mainChartPanel.add(new ChartPanel(recoveryChart));
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        Credits = new javax.swing.JTabbedPane();
        login = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        btnConfirm = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        btnGuest = new javax.swing.JButton();
        txtPassword = new javax.swing.JPasswordField();
        chkShowPassword = new javax.swing.JCheckBox();
        attemptlbl = new javax.swing.JLabel();
        userpane = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        welbl1 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        datelbl1 = new javax.swing.JLabel();
        quizstartbtn = new javax.swing.JButton();
        chatbtn1 = new javax.swing.JButton();
        creditbtn1 = new javax.swing.JButton();
        quizlbl1 = new javax.swing.JLabel();
        chatlbl1 = new javax.swing.JLabel();
        creditlbl1 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        Close1 = new javax.swing.JButton();
        userpane1 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        welbl2 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        datelbl2 = new javax.swing.JLabel();
        creditbtn2 = new javax.swing.JButton();
        quizlbl2 = new javax.swing.JLabel();
        chatlbl2 = new javax.swing.JLabel();
        creditlbl2 = new javax.swing.JLabel();
        creditbtn3 = new javax.swing.JButton();
        jLabel27 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        Close = new javax.swing.JButton();
        jPanel12 = new javax.swing.JPanel();
        Questionlbl = new javax.swing.JLabel();
        A1btn = new javax.swing.JRadioButton();
        A2btn = new javax.swing.JRadioButton();
        A3btn = new javax.swing.JRadioButton();
        A4btn = new javax.swing.JRadioButton();
        quizconfirmbtn = new javax.swing.JButton();
        timerlbl = new javax.swing.JLabel();
        resultpane = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        q1 = new javax.swing.JLabel();
        q2 = new javax.swing.JLabel();
        q3 = new javax.swing.JLabel();
        q4 = new javax.swing.JLabel();
        q5 = new javax.swing.JLabel();
        q6 = new javax.swing.JLabel();
        q7 = new javax.swing.JLabel();
        q8 = new javax.swing.JLabel();
        q9 = new javax.swing.JLabel();
        q10 = new javax.swing.JLabel();
        q11 = new javax.swing.JLabel();
        q12 = new javax.swing.JLabel();
        q13 = new javax.swing.JLabel();
        q14 = new javax.swing.JLabel();
        q15 = new javax.swing.JLabel();
        q16 = new javax.swing.JLabel();
        q17 = new javax.swing.JLabel();
        resultlbl = new javax.swing.JLabel();
        feedbacklbl = new javax.swing.JLabel();
        quizsubmitbtn = new javax.swing.JButton();
        quizretrybtn = new javax.swing.JButton();
        jPanel13 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        recordArea = new javax.swing.JTextArea();
        jLabel12 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        Sendbtn = new javax.swing.JButton();
        txtUserInput = new javax.swing.JTextField();
        Scrollpane = new javax.swing.JScrollPane();
        txtConversation = new javax.swing.JTextArea();
        Backbtn = new javax.swing.JButton();
        mainChartPanel = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        Databackbtn = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        Adminpane = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        welbl3 = new javax.swing.JLabel();
        jPanel15 = new javax.swing.JPanel();
        datelbl3 = new javax.swing.JLabel();
        quizstartbtn2 = new javax.swing.JButton();
        chatbtn3 = new javax.swing.JButton();
        Databtn = new javax.swing.JButton();
        quizlbl3 = new javax.swing.JLabel();
        chatlbl3 = new javax.swing.JLabel();
        creditlbl3 = new javax.swing.JLabel();
        creditbtn4 = new javax.swing.JButton();
        jLabel24 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        Close2 = new javax.swing.JButton();
        jPanel16 = new javax.swing.JPanel();
        backcreditsbtn = new javax.swing.JButton();
        jPanel17 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanel18 = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setBackground(new java.awt.Color(255, 204, 153));
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setUndecorated(true);

        Credits.setBackground(new java.awt.Color(255, 204, 153));
        Credits.setOpaque(true);

        login.setBackground(new java.awt.Color(255, 204, 153));

        jPanel2.setBackground(new java.awt.Color(153, 102, 0));
        jPanel2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 50)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 204));
        jLabel1.setText("Login");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 204));
        jLabel2.setText("UserName:");

        txtUsername.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtUsername.setForeground(new java.awt.Color(204, 204, 204));
        txtUsername.setText("username here");
        txtUsername.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtUsernameMouseClicked(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 204));
        jLabel3.setText("Password:");

        btnConfirm.setBackground(new java.awt.Color(0, 153, 153));
        btnConfirm.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnConfirm.setForeground(new java.awt.Color(255, 255, 204));
        btnConfirm.setText("Comfirm");
        btnConfirm.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnConfirm.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 204));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("be a guest?");

        btnGuest.setBackground(new java.awt.Color(0, 153, 153));
        btnGuest.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnGuest.setForeground(new java.awt.Color(255, 255, 204));
        btnGuest.setText("Guest");
        btnGuest.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnGuest.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuestActionPerformed(evt);
            }
        });

        txtPassword.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtPassword.setForeground(new java.awt.Color(204, 204, 204));
        txtPassword.setText("password here");
        txtPassword.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtPasswordMouseClicked(evt);
            }
        });

        chkShowPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkShowPasswordActionPerformed(evt);
            }
        });

        attemptlbl.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        attemptlbl.setForeground(new java.awt.Color(255, 255, 204));
        attemptlbl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        attemptlbl.setText("Attempt:");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(attemptlbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnGuest, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnConfirm, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 122, Short.MAX_VALUE))
                .addGap(207, 207, 207))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(chkShowPassword)
                .addContainerGap(142, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(185, 185, 185))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addGap(26, 26, 26)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(chkShowPassword)
                    .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(46, 46, 46)
                .addComponent(btnConfirm, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnGuest, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 54, Short.MAX_VALUE)
                .addComponent(attemptlbl, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34))
        );

        javax.swing.GroupLayout loginLayout = new javax.swing.GroupLayout(login);
        login.setLayout(loginLayout);
        loginLayout.setHorizontalGroup(
            loginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(loginLayout.createSequentialGroup()
                .addGap(509, 509, 509)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(407, Short.MAX_VALUE))
        );
        loginLayout.setVerticalGroup(
            loginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(loginLayout.createSequentialGroup()
                .addGap(135, 135, 135)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        Credits.addTab("login", login);

        userpane.setBackground(new java.awt.Color(255, 204, 153));

        jPanel4.setBackground(new java.awt.Color(153, 102, 0));
        jPanel4.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 50)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 204));
        jLabel8.setText("Main-Menu");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, 278, Short.MAX_VALUE)
                .addGap(8, 8, 8))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(0, 12, Short.MAX_VALUE)
                .addComponent(jLabel8))
        );

        jPanel7.setBackground(new java.awt.Color(153, 102, 0));
        jPanel7.setForeground(new java.awt.Color(204, 153, 0));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 204));
        jLabel9.setText("Welcome!");

        welbl1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        welbl1.setForeground(new java.awt.Color(255, 255, 204));
        welbl1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        welbl1.setText("Name");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(welbl1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap(79, Short.MAX_VALUE)
                .addComponent(jLabel9)
                .addGap(72, 72, 72))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(welbl1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel8.setBackground(new java.awt.Color(153, 102, 0));

        datelbl1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        datelbl1.setForeground(new java.awt.Color(255, 255, 204));
        datelbl1.setText("DATE TME");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(datelbl1, javax.swing.GroupLayout.DEFAULT_SIZE, 304, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(datelbl1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        quizstartbtn.setBackground(new java.awt.Color(0, 153, 204));
        quizstartbtn.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        quizstartbtn.setForeground(new java.awt.Color(255, 255, 204));
        quizstartbtn.setText("Start");
        quizstartbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                quizstartbtnActionPerformed(evt);
            }
        });

        chatbtn1.setBackground(new java.awt.Color(0, 153, 204));
        chatbtn1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        chatbtn1.setForeground(new java.awt.Color(255, 255, 204));
        chatbtn1.setText("Chat");
        chatbtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chatbtn1ActionPerformed(evt);
            }
        });

        creditbtn1.setBackground(new java.awt.Color(0, 153, 204));
        creditbtn1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        creditbtn1.setForeground(new java.awt.Color(255, 255, 204));
        creditbtn1.setText("Credits");
        creditbtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                creditbtn1ActionPerformed(evt);
            }
        });

        jLabel23.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication3/Spooky.png"))); // NOI18N

        jLabel25.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication3/Spooky (1).png"))); // NOI18N

        jLabel31.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication3/Spooky (3).png"))); // NOI18N

        Close1.setBackground(new java.awt.Color(51, 153, 255));
        Close1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Close1.setForeground(new java.awt.Color(255, 255, 204));
        Close1.setText("Close");
        Close1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Close1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout userpaneLayout = new javax.swing.GroupLayout(userpane);
        userpane.setLayout(userpaneLayout);
        userpaneLayout.setHorizontalGroup(
            userpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userpaneLayout.createSequentialGroup()
                .addGroup(userpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(userpaneLayout.createSequentialGroup()
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(298, 298, 298)
                        .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(userpaneLayout.createSequentialGroup()
                        .addGap(177, 177, 177)
                        .addGroup(userpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(quizlbl1)
                            .addComponent(quizstartbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(195, 195, 195)
                        .addGroup(userpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(Close1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(userpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(chatlbl1)
                                .addComponent(chatbtn1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel25, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                .addGroup(userpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(userpaneLayout.createSequentialGroup()
                        .addGap(166, 166, 166)
                        .addComponent(creditlbl1)
                        .addGap(0, 366, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, userpaneLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(userpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(userpaneLayout.createSequentialGroup()
                                .addGap(135, 135, 135)
                                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(creditbtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)))))
        );
        userpaneLayout.setVerticalGroup(
            userpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userpaneLayout.createSequentialGroup()
                .addGroup(userpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(78, 78, 78)
                .addGroup(userpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 151, Short.MAX_VALUE)
                .addGroup(userpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(userpaneLayout.createSequentialGroup()
                        .addComponent(chatlbl1)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(userpaneLayout.createSequentialGroup()
                        .addGroup(userpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(creditlbl1)
                            .addComponent(quizlbl1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 145, Short.MAX_VALUE)
                        .addGroup(userpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(chatbtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(quizstartbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(creditbtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(139, 139, 139)
                        .addComponent(Close1, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(226, 226, 226))))
        );

        Credits.addTab("User", userpane);

        userpane1.setBackground(new java.awt.Color(255, 204, 153));

        jPanel5.setBackground(new java.awt.Color(153, 102, 0));
        jPanel5.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 50)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 204));
        jLabel10.setText("Main-Menu");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, 278, Short.MAX_VALUE)
                .addGap(8, 8, 8))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addGap(0, 12, Short.MAX_VALUE)
                .addComponent(jLabel10))
        );

        jPanel9.setBackground(new java.awt.Color(153, 102, 0));
        jPanel9.setForeground(new java.awt.Color(204, 153, 0));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 204));
        jLabel11.setText("Welcome!");

        welbl2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        welbl2.setForeground(new java.awt.Color(255, 255, 204));
        welbl2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        welbl2.setText("Name");

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(welbl2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                .addContainerGap(79, Short.MAX_VALUE)
                .addComponent(jLabel11)
                .addGap(72, 72, 72))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(welbl2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel10.setBackground(new java.awt.Color(153, 102, 0));

        datelbl2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        datelbl2.setForeground(new java.awt.Color(255, 255, 204));
        datelbl2.setText("DATE TME");

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(datelbl2, javax.swing.GroupLayout.DEFAULT_SIZE, 304, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(datelbl2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        creditbtn2.setBackground(new java.awt.Color(0, 153, 204));
        creditbtn2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        creditbtn2.setForeground(new java.awt.Color(255, 255, 204));
        creditbtn2.setText("Proceed");
        creditbtn2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                creditbtn2ActionPerformed(evt);
            }
        });

        creditbtn3.setBackground(new java.awt.Color(0, 153, 204));
        creditbtn3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        creditbtn3.setForeground(new java.awt.Color(255, 255, 204));
        creditbtn3.setText("Credits");
        creditbtn3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                creditbtn3ActionPerformed(evt);
            }
        });

        jLabel27.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication3/Spooky (2).png"))); // NOI18N

        jLabel29.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication3/Spooky (3).png"))); // NOI18N

        Close.setBackground(new java.awt.Color(51, 153, 255));
        Close.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Close.setForeground(new java.awt.Color(255, 255, 204));
        Close.setText("Close");
        Close.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CloseActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout userpane1Layout = new javax.swing.GroupLayout(userpane1);
        userpane1.setLayout(userpane1Layout);
        userpane1Layout.setHorizontalGroup(
            userpane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userpane1Layout.createSequentialGroup()
                .addGroup(userpane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(userpane1Layout.createSequentialGroup()
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(250, 250, 250)
                        .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(userpane1Layout.createSequentialGroup()
                        .addGap(427, 427, 427)
                        .addComponent(quizlbl2)
                        .addGap(352, 352, 352)
                        .addComponent(jLabel29, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(chatlbl2)))
                .addGroup(userpane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(userpane1Layout.createSequentialGroup()
                        .addGap(0, 146, Short.MAX_VALUE)
                        .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(userpane1Layout.createSequentialGroup()
                        .addGap(256, 256, 256)
                        .addComponent(creditlbl2)
                        .addGap(0, 0, Short.MAX_VALUE))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, userpane1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(userpane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(creditbtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(116, 116, 116)
                .addComponent(creditbtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(501, 501, 501))
            .addGroup(userpane1Layout.createSequentialGroup()
                .addGap(599, 599, 599)
                .addComponent(Close, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        userpane1Layout.setVerticalGroup(
            userpane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userpane1Layout.createSequentialGroup()
                .addGroup(userpane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 230, Short.MAX_VALUE)
                .addGroup(userpane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, userpane1Layout.createSequentialGroup()
                        .addGroup(userpane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(chatlbl2)
                            .addComponent(creditlbl2)
                            .addComponent(quizlbl2))
                        .addGap(32, 32, 32))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, userpane1Layout.createSequentialGroup()
                        .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED))
                    .addGroup(userpane1Layout.createSequentialGroup()
                        .addComponent(jLabel29, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addGroup(userpane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(creditbtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(creditbtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(222, 222, 222)
                .addComponent(Close, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(275, Short.MAX_VALUE))
        );

        Credits.addTab("Guest", userpane1);

        jPanel12.setBackground(new java.awt.Color(102, 153, 255));

        Questionlbl.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Questionlbl.setForeground(new java.awt.Color(255, 255, 204));
        Questionlbl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Questionlbl.setText("Question:");

        A1btn.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup1.add(A1btn);
        A1btn.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        A1btn.setForeground(new java.awt.Color(0, 102, 204));
        A1btn.setText("answer");
        A1btn.setOpaque(true);
        A1btn.setPreferredSize(new java.awt.Dimension(100, 60));

        A2btn.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup1.add(A2btn);
        A2btn.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        A2btn.setForeground(new java.awt.Color(0, 102, 204));
        A2btn.setText("answer");
        A2btn.setOpaque(true);
        A2btn.setPreferredSize(new java.awt.Dimension(100, 60));

        A3btn.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup1.add(A3btn);
        A3btn.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        A3btn.setForeground(new java.awt.Color(0, 102, 204));
        A3btn.setText("answer");
        A3btn.setOpaque(true);
        A3btn.setPreferredSize(new java.awt.Dimension(100, 60));

        A4btn.setBackground(new java.awt.Color(255, 255, 255));
        buttonGroup1.add(A4btn);
        A4btn.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        A4btn.setForeground(new java.awt.Color(0, 102, 204));
        A4btn.setText("answer");
        A4btn.setOpaque(true);
        A4btn.setPreferredSize(new java.awt.Dimension(100, 60));

        quizconfirmbtn.setBackground(new java.awt.Color(255, 255, 204));
        quizconfirmbtn.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        quizconfirmbtn.setForeground(new java.awt.Color(0, 153, 204));
        quizconfirmbtn.setText("Comfirm");
        quizconfirmbtn.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        quizconfirmbtn.setPreferredSize(new java.awt.Dimension(150, 100));
        quizconfirmbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                quizconfirmbtnActionPerformed(evt);
            }
        });

        timerlbl.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        timerlbl.setForeground(new java.awt.Color(255, 255, 204));
        timerlbl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        timerlbl.setText("30");

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel12Layout.createSequentialGroup()
                .addGap(0, 657, Short.MAX_VALUE)
                .addComponent(quizconfirmbtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(637, 637, 637))
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addGap(540, 540, 540)
                        .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(A4btn, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(A3btn, javax.swing.GroupLayout.PREFERRED_SIZE, 501, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(A1btn, javax.swing.GroupLayout.PREFERRED_SIZE, 501, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(A2btn, javax.swing.GroupLayout.PREFERRED_SIZE, 501, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addGap(270, 270, 270)
                        .addComponent(Questionlbl, javax.swing.GroupLayout.PREFERRED_SIZE, 1000, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addGap(697, 697, 697)
                        .addComponent(timerlbl, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(67, 67, 67)
                .addComponent(timerlbl)
                .addGap(32, 32, 32)
                .addComponent(Questionlbl, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(164, 164, 164)
                .addComponent(A1btn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(A2btn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(A3btn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(A4btn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(47, 47, 47)
                .addComponent(quizconfirmbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(313, Short.MAX_VALUE))
        );

        Credits.addTab("Quiz", jPanel12);

        resultpane.setBackground(new java.awt.Color(102, 153, 255));
        resultpane.setForeground(new java.awt.Color(0, 153, 255));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 204));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Result");

        q1.setBackground(new java.awt.Color(255, 255, 0));
        q1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        q1.setForeground(new java.awt.Color(153, 153, 255));
        q1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        q1.setText("Q1");
        q1.setOpaque(true);

        q2.setBackground(new java.awt.Color(255, 255, 0));
        q2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        q2.setForeground(new java.awt.Color(153, 153, 255));
        q2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        q2.setText("Q2");
        q2.setOpaque(true);

        q3.setBackground(new java.awt.Color(255, 255, 0));
        q3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        q3.setForeground(new java.awt.Color(153, 153, 255));
        q3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        q3.setText("Q3");
        q3.setOpaque(true);

        q4.setBackground(new java.awt.Color(255, 255, 0));
        q4.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        q4.setForeground(new java.awt.Color(153, 153, 255));
        q4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        q4.setText("Q4");
        q4.setOpaque(true);

        q5.setBackground(new java.awt.Color(255, 255, 0));
        q5.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        q5.setForeground(new java.awt.Color(153, 153, 255));
        q5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        q5.setText("Q5");
        q5.setOpaque(true);

        q6.setBackground(new java.awt.Color(255, 255, 0));
        q6.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        q6.setForeground(new java.awt.Color(153, 153, 255));
        q6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        q6.setText("Q6");
        q6.setOpaque(true);

        q7.setBackground(new java.awt.Color(255, 255, 0));
        q7.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        q7.setForeground(new java.awt.Color(153, 153, 255));
        q7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        q7.setText("Q7");
        q7.setOpaque(true);

        q8.setBackground(new java.awt.Color(255, 255, 0));
        q8.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        q8.setForeground(new java.awt.Color(153, 153, 255));
        q8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        q8.setText("Q8");
        q8.setOpaque(true);

        q9.setBackground(new java.awt.Color(255, 255, 0));
        q9.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        q9.setForeground(new java.awt.Color(153, 153, 255));
        q9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        q9.setText("Q9");
        q9.setOpaque(true);

        q10.setBackground(new java.awt.Color(255, 255, 0));
        q10.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        q10.setForeground(new java.awt.Color(153, 153, 255));
        q10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        q10.setText("Q10");
        q10.setOpaque(true);
        q10.setPreferredSize(new java.awt.Dimension(50, 32));

        q11.setBackground(new java.awt.Color(255, 255, 0));
        q11.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        q11.setForeground(new java.awt.Color(153, 153, 255));
        q11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        q11.setText("Q11");
        q11.setOpaque(true);
        q11.setPreferredSize(new java.awt.Dimension(50, 32));

        q12.setBackground(new java.awt.Color(255, 255, 0));
        q12.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        q12.setForeground(new java.awt.Color(153, 153, 255));
        q12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        q12.setText("Q12");
        q12.setOpaque(true);
        q12.setPreferredSize(new java.awt.Dimension(50, 32));

        q13.setBackground(new java.awt.Color(255, 255, 0));
        q13.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        q13.setForeground(new java.awt.Color(153, 153, 255));
        q13.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        q13.setText("Q13");
        q13.setOpaque(true);
        q13.setPreferredSize(new java.awt.Dimension(50, 32));

        q14.setBackground(new java.awt.Color(255, 255, 0));
        q14.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        q14.setForeground(new java.awt.Color(153, 153, 255));
        q14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        q14.setText("Q14");
        q14.setOpaque(true);
        q14.setPreferredSize(new java.awt.Dimension(50, 32));

        q15.setBackground(new java.awt.Color(255, 255, 0));
        q15.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        q15.setForeground(new java.awt.Color(153, 153, 255));
        q15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        q15.setText("Q15");
        q15.setOpaque(true);
        q15.setPreferredSize(new java.awt.Dimension(50, 32));

        q16.setBackground(new java.awt.Color(255, 255, 0));
        q16.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        q16.setForeground(new java.awt.Color(153, 153, 255));
        q16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        q16.setText("Q16");
        q16.setOpaque(true);
        q16.setPreferredSize(new java.awt.Dimension(50, 32));

        q17.setBackground(new java.awt.Color(255, 255, 0));
        q17.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        q17.setForeground(new java.awt.Color(153, 153, 255));
        q17.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        q17.setText("Q17");
        q17.setOpaque(true);
        q17.setPreferredSize(new java.awt.Dimension(50, 32));

        resultlbl.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        resultlbl.setForeground(new java.awt.Color(255, 255, 204));
        resultlbl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        resultlbl.setText("0/17");

        feedbacklbl.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        feedbacklbl.setForeground(new java.awt.Color(255, 255, 204));
        feedbacklbl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        feedbacklbl.setText("Feedback");

        quizsubmitbtn.setBackground(new java.awt.Color(204, 255, 204));
        quizsubmitbtn.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        quizsubmitbtn.setForeground(new java.awt.Color(0, 102, 204));
        quizsubmitbtn.setText("Submit");
        quizsubmitbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                quizsubmitbtnActionPerformed(evt);
            }
        });

        quizretrybtn.setBackground(new java.awt.Color(255, 204, 204));
        quizretrybtn.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        quizretrybtn.setForeground(new java.awt.Color(0, 102, 204));
        quizretrybtn.setText("Retry");
        quizretrybtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                quizretrybtnActionPerformed(evt);
            }
        });

        jPanel13.setBackground(new java.awt.Color(255, 255, 153));

        recordArea.setEditable(false);
        recordArea.setColumns(20);
        recordArea.setLineWrap(true);
        recordArea.setRows(5);
        recordArea.setWrapStyleWord(true);
        jScrollPane1.setViewportView(recordArea);

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(0, 102, 204));
        jLabel12.setText("History");

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel13Layout.createSequentialGroup()
                .addContainerGap(194, Short.MAX_VALUE)
                .addComponent(jLabel12)
                .addGap(161, 161, 161))
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel13Layout.createSequentialGroup()
                .addGap(0, 23, Short.MAX_VALUE)
                .addComponent(jLabel12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 468, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout resultpaneLayout = new javax.swing.GroupLayout(resultpane);
        resultpane.setLayout(resultpaneLayout);
        resultpaneLayout.setHorizontalGroup(
            resultpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(resultpaneLayout.createSequentialGroup()
                .addContainerGap(230, Short.MAX_VALUE)
                .addGroup(resultpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, resultpaneLayout.createSequentialGroup()
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(686, 686, 686))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, resultpaneLayout.createSequentialGroup()
                        .addGroup(resultpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, resultpaneLayout.createSequentialGroup()
                                .addComponent(q1, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(q2, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(q3, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(q4, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(q5, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(q6, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(resultpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(resultpaneLayout.createSequentialGroup()
                                        .addComponent(q7, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(q8, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(q9, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(q10, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(q11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(resultpaneLayout.createSequentialGroup()
                                        .addComponent(quizretrybtn, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(quizsubmitbtn)))
                                .addGap(5, 5, 5)
                                .addComponent(q12, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, resultpaneLayout.createSequentialGroup()
                                .addGroup(resultpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(feedbacklbl, javax.swing.GroupLayout.DEFAULT_SIZE, 210, Short.MAX_VALUE)
                                    .addComponent(resultlbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(98, 98, 98)))
                        .addGroup(resultpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(resultpaneLayout.createSequentialGroup()
                                .addComponent(q13, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(q14, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(q15, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(q16, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(q17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(135, 135, 135))))
        );
        resultpaneLayout.setVerticalGroup(
            resultpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(resultpaneLayout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(resultpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(q1, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(q2, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(q3, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(q4, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(q5, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(q6, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(q7, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(q8, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(q9, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(q10, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(q11, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(q12, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(q13, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(q14, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(q15, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(q16, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(q17, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(resultpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(resultpaneLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(resultlbl, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(73, 73, 73)
                        .addComponent(feedbacklbl, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(66, 66, 66)
                        .addGroup(resultpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(quizretrybtn)
                            .addComponent(quizsubmitbtn)))
                    .addGroup(resultpaneLayout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(319, Short.MAX_VALUE))
        );

        Credits.addTab("Result", resultpane);

        jPanel14.setBackground(new java.awt.Color(102, 153, 255));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 204));
        jLabel13.setText("KursoBot");

        Sendbtn.setBackground(new java.awt.Color(255, 255, 204));
        Sendbtn.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        Sendbtn.setForeground(new java.awt.Color(0, 153, 204));
        Sendbtn.setText("Send");
        Sendbtn.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Sendbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SendbtnActionPerformed(evt);
            }
        });

        txtUserInput.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtUserInputMouseClicked(evt);
            }
        });

        txtConversation.setEditable(false);
        txtConversation.setBackground(new java.awt.Color(153, 204, 255));
        txtConversation.setColumns(20);
        txtConversation.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txtConversation.setForeground(new java.awt.Color(255, 255, 204));
        txtConversation.setLineWrap(true);
        txtConversation.setRows(5);
        txtConversation.setWrapStyleWord(true);
        Scrollpane.setViewportView(txtConversation);

        Backbtn.setBackground(new java.awt.Color(255, 255, 204));
        Backbtn.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Backbtn.setForeground(new java.awt.Color(0, 153, 204));
        Backbtn.setText("Back");
        Backbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackbtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel14Layout.createSequentialGroup()
                        .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(Scrollpane, javax.swing.GroupLayout.PREFERRED_SIZE, 606, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel14Layout.createSequentialGroup()
                                .addComponent(Sendbtn)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtUserInput, javax.swing.GroupLayout.PREFERRED_SIZE, 520, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(382, 382, 382))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel14Layout.createSequentialGroup()
                        .addComponent(jLabel13)
                        .addGap(623, 623, 623))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel14Layout.createSequentialGroup()
                        .addComponent(Backbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 246, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(567, 567, 567))))
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Scrollpane, javax.swing.GroupLayout.PREFERRED_SIZE, 592, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(Sendbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtUserInput, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(57, 57, 57)
                .addComponent(Backbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        Credits.addTab("ChatBot", jPanel14);

        mainChartPanel.setBackground(new java.awt.Color(153, 153, 255));
        mainChartPanel.setLayout(new java.awt.GridLayout(4, 2, 1, 1));

        jPanel3.setBackground(new java.awt.Color(153, 153, 255));

        Databackbtn.setBackground(new java.awt.Color(255, 255, 204));
        Databackbtn.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Databackbtn.setForeground(new java.awt.Color(0, 153, 255));
        Databackbtn.setText("Back");
        Databackbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DatabackbtnActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 204));
        jLabel6.setText("Patient and Diseases Monitoring");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(Databackbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel6)))
                .addContainerGap(878, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addComponent(Databackbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, 108, Short.MAX_VALUE)
                .addGap(42, 42, 42))
        );

        mainChartPanel.add(jPanel3);

        Credits.addTab("Data", mainChartPanel);

        Adminpane.setBackground(new java.awt.Color(255, 204, 153));

        jPanel6.setBackground(new java.awt.Color(153, 102, 0));
        jPanel6.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 50)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 204));
        jLabel14.setText("Main-Menu");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, 278, Short.MAX_VALUE)
                .addGap(8, 8, 8))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addGap(0, 12, Short.MAX_VALUE)
                .addComponent(jLabel14))
        );

        jPanel11.setBackground(new java.awt.Color(153, 102, 0));
        jPanel11.setForeground(new java.awt.Color(204, 153, 0));

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 204));
        jLabel15.setText("Welcome!");

        welbl3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        welbl3.setForeground(new java.awt.Color(255, 255, 204));
        welbl3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        welbl3.setText("Name");

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(welbl3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createSequentialGroup()
                .addContainerGap(79, Short.MAX_VALUE)
                .addComponent(jLabel15)
                .addGap(72, 72, 72))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(welbl3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel15.setBackground(new java.awt.Color(153, 102, 0));

        datelbl3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        datelbl3.setForeground(new java.awt.Color(255, 255, 204));
        datelbl3.setText("DATE TME");

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(datelbl3, javax.swing.GroupLayout.DEFAULT_SIZE, 304, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(datelbl3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        quizstartbtn2.setBackground(new java.awt.Color(0, 153, 204));
        quizstartbtn2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        quizstartbtn2.setForeground(new java.awt.Color(255, 255, 204));
        quizstartbtn2.setText("Start");
        quizstartbtn2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                quizstartbtn2ActionPerformed(evt);
            }
        });

        chatbtn3.setBackground(new java.awt.Color(0, 153, 204));
        chatbtn3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        chatbtn3.setForeground(new java.awt.Color(255, 255, 204));
        chatbtn3.setText("Chat");
        chatbtn3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chatbtn3ActionPerformed(evt);
            }
        });

        Databtn.setBackground(new java.awt.Color(0, 153, 204));
        Databtn.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Databtn.setForeground(new java.awt.Color(255, 255, 204));
        Databtn.setText("Proceed");
        Databtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DatabtnActionPerformed(evt);
            }
        });

        creditbtn4.setBackground(new java.awt.Color(0, 153, 204));
        creditbtn4.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        creditbtn4.setForeground(new java.awt.Color(255, 255, 204));
        creditbtn4.setText("Credits");
        creditbtn4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                creditbtn4ActionPerformed(evt);
            }
        });

        jLabel24.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication3/Spooky.png"))); // NOI18N

        jLabel26.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication3/Spooky (1).png"))); // NOI18N

        jLabel28.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication3/Spooky (2).png"))); // NOI18N

        jLabel30.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication3/Spooky (3).png"))); // NOI18N

        Close2.setBackground(new java.awt.Color(51, 153, 255));
        Close2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Close2.setForeground(new java.awt.Color(255, 255, 204));
        Close2.setText("Close");
        Close2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Close2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout AdminpaneLayout = new javax.swing.GroupLayout(Adminpane);
        Adminpane.setLayout(AdminpaneLayout);
        AdminpaneLayout.setHorizontalGroup(
            AdminpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(AdminpaneLayout.createSequentialGroup()
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(298, 298, 298)
                .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(AdminpaneLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(544, 544, 544)
                .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(AdminpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(AdminpaneLayout.createSequentialGroup()
                        .addGap(136, 136, 136)
                        .addComponent(creditlbl3)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, AdminpaneLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30))))
            .addGroup(AdminpaneLayout.createSequentialGroup()
                .addGroup(AdminpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(AdminpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(AdminpaneLayout.createSequentialGroup()
                            .addGap(427, 427, 427)
                            .addComponent(quizlbl3))
                        .addGroup(AdminpaneLayout.createSequentialGroup()
                            .addContainerGap()
                            .addComponent(quizstartbtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(149, 149, 149)
                            .addComponent(chatbtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGroup(AdminpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(AdminpaneLayout.createSequentialGroup()
                        .addGap(284, 284, 284)
                        .addComponent(chatlbl3)
                        .addContainerGap())
                    .addGroup(AdminpaneLayout.createSequentialGroup()
                        .addGap(145, 145, 145)
                        .addComponent(Databtn, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(creditbtn4, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, AdminpaneLayout.createSequentialGroup()
                .addContainerGap(554, Short.MAX_VALUE)
                .addComponent(Close2, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(662, 662, 662))
        );
        AdminpaneLayout.setVerticalGroup(
            AdminpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(AdminpaneLayout.createSequentialGroup()
                .addGroup(AdminpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 206, Short.MAX_VALUE)
                .addGroup(AdminpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(37, 37, 37)
                .addComponent(chatlbl3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(AdminpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(creditlbl3)
                    .addComponent(quizlbl3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 125, Short.MAX_VALUE)
                .addGroup(AdminpaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(chatbtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(quizstartbtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(creditbtn4, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Databtn, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(166, 166, 166)
                .addComponent(Close2, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(199, 199, 199))
        );

        Credits.addTab("Admin", Adminpane);

        jPanel16.setBackground(new java.awt.Color(255, 204, 153));

        backcreditsbtn.setBackground(new java.awt.Color(255, 255, 204));
        backcreditsbtn.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        backcreditsbtn.setForeground(new java.awt.Color(0, 153, 204));
        backcreditsbtn.setText("Back");
        backcreditsbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backcreditsbtnActionPerformed(evt);
            }
        });

        jPanel17.setBackground(new java.awt.Color(204, 102, 0));

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 204));
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel16.setText("Instructor");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 204));
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("Norris Alexis Amora");

        javax.swing.GroupLayout jPanel17Layout = new javax.swing.GroupLayout(jPanel17);
        jPanel17.setLayout(jPanel17Layout);
        jPanel17Layout.setHorizontalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel17Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, 252, Short.MAX_VALUE))
                .addGap(103, 103, 103))
        );
        jPanel17Layout.setVerticalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(35, Short.MAX_VALUE))
        );

        jPanel18.setBackground(new java.awt.Color(255, 153, 0));

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 204));
        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel17.setText("Member");

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(255, 255, 204));
        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel18.setText("Landicho Vincent P.");

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 204));
        jLabel19.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel19.setText("Enabore John Gabrielle");

        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 204));
        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel20.setText("Mendoza, Angeles, A.");

        jLabel21.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(255, 255, 204));
        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("Antoque, Dustine Faith A.");

        jLabel22.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 204));
        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel22.setText("Cabiles, Amazing Grace O. ");

        javax.swing.GroupLayout jPanel18Layout = new javax.swing.GroupLayout(jPanel18);
        jPanel18.setLayout(jPanel18Layout);
        jPanel18Layout.setHorizontalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addContainerGap(48, Short.MAX_VALUE)
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel18Layout.createSequentialGroup()
                        .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(91, 91, 91))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel18Layout.createSequentialGroup()
                        .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(72, 72, 72))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel18Layout.createSequentialGroup()
                        .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 363, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 363, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 363, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(33, 33, 33))))
        );
        jPanel18Layout.setVerticalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(45, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addGap(0, 543, Short.MAX_VALUE)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel16Layout.createSequentialGroup()
                        .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(457, 457, 457))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel16Layout.createSequentialGroup()
                        .addComponent(backcreditsbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(594, 594, 594))))
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addComponent(jPanel17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(backcreditsbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(301, Short.MAX_VALUE))
        );

        Credits.addTab("Credits", jPanel16);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Credits, javax.swing.GroupLayout.DEFAULT_SIZE, 1444, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(Credits)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtUsernameMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtUsernameMouseClicked
        if(txtUsername.getText().equals("username here")){
            txtUsername.setText("");
            txtUsername.setForeground(Color.BLACK);
        }
    }//GEN-LAST:event_txtUsernameMouseClicked

    private void btnConfirmActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmActionPerformed
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        // 1. Empty field validation
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Username and Password cannot be empty!",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
        }
        // 2. Password format validation
        if (!isValidPassword(password)) {
            JOptionPane.showMessageDialog(this,
                "Password must be at least 8 characters long\n and contain uppercase, lowercase, and a number.",
                "Invalid Password Format",
                JOptionPane.ERROR_MESSAGE);
            logattemp(logAttempts++);
            return;
        }
        // 3. Sample accounts (temporary / hardcoded)
        // Admin
        if (username.equals("admin") && password.equals("Admin123")) {
            JOptionPane.showMessageDialog(this, "Welcome Admin!");
            welbl3.setText("ADMIN");
            loguser = 7;
            Credits.setSelectedIndex(7);
            return;
        }

        // User
        if (username.equals("user") && password.equals("User1234")) {
            JOptionPane.showMessageDialog(this, "Welcome User!");
            welbl1.setText("USER");
            loguser = 1;
            Credits.setSelectedIndex(1);
        }
        else{
            JOptionPane.showMessageDialog(this,
                "Username does'nt exist please enter an existing username",
                "Invalid Username Format",
                JOptionPane.ERROR_MESSAGE);
            logattemp(logAttempts++);
        }
    }//GEN-LAST:event_btnConfirmActionPerformed

    private void btnGuestActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuestActionPerformed
        loguser = 2;
        welbl2.setText("GUEST");
        Credits.setSelectedIndex(2);//moves to main menu
    }//GEN-LAST:event_btnGuestActionPerformed

    private void txtPasswordMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtPasswordMouseClicked
        String input =String.valueOf(txtPassword.getPassword());
        if(input.equals("password here")){
            txtPassword.setText("");
            txtPassword.setForeground(Color.BLACK);
        }
    }//GEN-LAST:event_txtPasswordMouseClicked

    private void chkShowPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkShowPasswordActionPerformed
        if (chkShowPassword.isSelected()) {
            txtPassword.setEchoChar((char) 0);
        } else {
            txtPassword.setEchoChar('•');
        }
    }//GEN-LAST:event_chkShowPasswordActionPerformed

    private void quizstartbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_quizstartbtnActionPerformed
        quizitem = 0;
        score = 0;
        quizItems(quizitem);
        Credits.setSelectedIndex(3);//moves to quiz
    }//GEN-LAST:event_quizstartbtnActionPerformed

    private void chatbtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chatbtn1ActionPerformed
        name = JOptionPane.showInputDialog(
            this,
            "Enter your name:",
            "Input your name",
            JOptionPane.PLAIN_MESSAGE
        );
        if (name == null || name.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please enter your name");
            return;
        }
        Credits.setSelectedIndex(5);//move to chat bot
    }//GEN-LAST:event_chatbtn1ActionPerformed

    private void quizconfirmbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_quizconfirmbtnActionPerformed
        String selectedAnswer = "";
        //get selected answer
        if (A1btn.isSelected()) {
            selectedAnswer = A1btn.getText();
        } else if (A2btn.isSelected()) {
            selectedAnswer = A2btn.getText();
        } else if (A3btn.isSelected()) {
            selectedAnswer = A3btn.getText();
        } else if (A4btn.isSelected()) {
            selectedAnswer = A4btn.getText();
        }
        //compare the Correct answer
        if(!selectedAnswer.isEmpty() && selectedAnswer.equals(correctAnswer)){
            //JOptionPane.showMessageDialog(this, "Correct!");
            //score next question
            score++;
            item = true;
            Items(quizitem);
            nextQuestion();
        }
        else{
            //JOptionPane.showMessageDialog(this, "Wrong!");
            //next question
            item = false;
            Items(quizitem);
            nextQuestion();
        }
    }//GEN-LAST:event_quizconfirmbtnActionPerformed

    private void quizsubmitbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_quizsubmitbtnActionPerformed
        // Ask for name
        //clearRecords();
        String name = JOptionPane.showInputDialog(
            this,
            "Enter your name:",
            "Quiz Completed",
            JOptionPane.PLAIN_MESSAGE
        );

        // If user clicks Cancel or enters nothing
        if (name == null || name.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Name is required to save your score.");
            return;
        }

        // Save record
        savedRecord(name.trim(), score);

        // Load records in result panel
        loadRecords();
        Credits.setSelectedIndex(loguser);//moves to quiz
    }//GEN-LAST:event_quizsubmitbtnActionPerformed

    private void quizretrybtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_quizretrybtnActionPerformed
        quizitem = 0;
        score = 0 ;
        quizItems(quizitem);
        Credits.setSelectedIndex(3);//moves to quiz
    }//GEN-LAST:event_quizretrybtnActionPerformed

    private void SendbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SendbtnActionPerformed

        String input = txtUserInput.getText();
        txtUserInput.setText("");
        userinput = input.toLowerCase();
        txtUserInput.setText("");

        if (input.isEmpty()) return;

        txtConversation.append("You: " + input + "\n");
        // STEP 0 – NAME
        if (questionNumber.equals("o")) {
            name = input;
            txtConversation.append("Bot: Kumusta, " + name + "! Handa akong tulungan ka sa pagpili ng kurso sa kolehiyo.\n");
            txtConversation.append("Bot: Mahilig ka ba sa Math at Logic? (Oo/Hindi)\n");
            questionNumber = "1";
            return;
        }

        // STEP 1
        if (questionNumber.equals("1")) {
            if (input.equalsIgnoreCase("oo")) {
                txtConversation.append("Bot: Interesado ka rin ba sa computer at technology? (Oo/Hindi)\n");
                questionNumber = "2";
            } else if (input.equalsIgnoreCase("hindi")) {
                txtConversation.append("Bot: Mahilig ka ba sa sining at malikhaing gawain? (Oo/Hindi)\n");
                questionNumber = "3";
            } else {
                txtConversation.append("Bot: Oo o Hindi lang po.\n");
            }
            return;
        }

        // STEP 2
        if (questionNumber.equals("2")) {
            if (input.equalsIgnoreCase("oo")) {
                txtConversation.append("Bot: Bagay sa iyo ang Computer Science o IT.\n");
            } else if (input.equalsIgnoreCase("hindi")) {
                txtConversation.append("Bot: Maaari mong subukan ang Engineering o Statistics.\n");
            } else {
                txtConversation.append("Bot: Oo o Hindi lang po.\n");
                return;
            }
            txtConversation.append("Bot: Nakatulong ba ang impormasyong ito? (Oo/Hindi)\n");
            questionNumber = "7";
            return;
        }

        // STEP 3
        if (questionNumber.equals("3")) {
            if (input.equalsIgnoreCase("oo")) {
                txtConversation.append("Bot: Pwede sa iyo ang Fine Arts o Multimedia Arts.\n");
                txtConversation.append("Bot: Nakatulong ba ang impormasyong ito? (Oo/Hindi)\n");
                questionNumber = "7";
            } else if (input.equalsIgnoreCase("hindi")) {
                txtConversation.append("Bot: Interesado ka ba sa Business at Economics? (Oo/Hindi)\n");
                questionNumber = "5";
            } else {
                txtConversation.append("Bot: Oo o Hindi lang po.\n");
            }
            return;
        }

        // STEP 5
        if (questionNumber.equals("5")) {
            if (input.equalsIgnoreCase("oo")) {
                txtConversation.append("Bot: Bagay sa iyo ang Business Administration o Economics.\n");
            } else if (input.equalsIgnoreCase("hindi")) {
                txtConversation.append("Bot: Pwede mong subukan ang Education o Psychology.\n");
            } else {
                txtConversation.append("Bot: Oo o Hindi lang po.\n");
                return;
            }
            txtConversation.append("Bot: Nakatulong ba ang impormasyong ito? (Oo/Hindi)\n");
            questionNumber = "7";
            return;
        }

        // STEP 7 – FEEDBACK
        if (questionNumber.equals("7")) {
            if (input.equalsIgnoreCase("oo")) {
                txtConversation.append("Bot: Salamat sa pakikipag-usap, " + name + "!\n");
                questionNumber = "o";
            } else if (input.equalsIgnoreCase("hindi")) {
                txtConversation.append("Bot: Gusto mo pa ba ng ibang rekomendasyon? (Oo/Hindi)\n");
                questionNumber = "8";
            } else {
                txtConversation.append("Bot: Oo o Hindi lang po.\n");
            }
            return;
        }

        // STEP 8 – TRY AGAIN
        if (questionNumber.equals("8")) {
            if (input.equalsIgnoreCase("oo")) {
                txtConversation.append("Bot: Sige! Simulan ulit natin.\n");
                txtConversation.append("Bot: Mahilig ka ba sa Math at Logic? (Oo/Hindi)\n");
                questionNumber = "1";
            } else if (input.equalsIgnoreCase("hindi")) {
                txtConversation.append("Bot: Salamat sa pakikipag-usap, " + name + "! 😊\n");
                questionNumber = "o";
            } else {
                txtConversation.append("Bot: Oo o Hindi lang po.\n");
            }
        }
    }//GEN-LAST:event_SendbtnActionPerformed

    private void txtUserInputMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtUserInputMouseClicked
        txtUserInput.setText("");
    }//GEN-LAST:event_txtUserInputMouseClicked

    private void BackbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackbtnActionPerformed
        txtConversation.setText("");
        Credits.setSelectedIndex(loguser);//moves to quiz
    }//GEN-LAST:event_BackbtnActionPerformed

    private void quizstartbtn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_quizstartbtn2ActionPerformed
        quizitem = 0;
        score = 0;
        quizItems(quizitem);
        Credits.setSelectedIndex(3);//moves to quiz
    }//GEN-LAST:event_quizstartbtn2ActionPerformed

    private void chatbtn3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chatbtn3ActionPerformed
            name = JOptionPane.showInputDialog(
            this,
            "Enter your name:",
            "Input your name",
            JOptionPane.PLAIN_MESSAGE
        );
        if (name == null || name.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please enter your name");
            return;
        }
        Credits.setSelectedIndex(5);//move to chat bot
    }//GEN-LAST:event_chatbtn3ActionPerformed

    private void DatabtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DatabtnActionPerformed
        Credits.setSelectedIndex(6);//moves to quiz
    }//GEN-LAST:event_DatabtnActionPerformed

    private void DatabackbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DatabackbtnActionPerformed
        Credits.setSelectedIndex(loguser);
    }//GEN-LAST:event_DatabackbtnActionPerformed

    private void creditbtn3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_creditbtn3ActionPerformed
      Credits.setSelectedIndex(8);
    }//GEN-LAST:event_creditbtn3ActionPerformed

    private void creditbtn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_creditbtn2ActionPerformed
        Credits.setSelectedIndex(6);//moves to quiz
    }//GEN-LAST:event_creditbtn2ActionPerformed

    private void creditbtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_creditbtn1ActionPerformed
     Credits.setSelectedIndex(8);//moves to quiz
    }//GEN-LAST:event_creditbtn1ActionPerformed

    private void creditbtn4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_creditbtn4ActionPerformed
     Credits.setSelectedIndex(8);//moves to quiz
    }//GEN-LAST:event_creditbtn4ActionPerformed

    private void backcreditsbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backcreditsbtnActionPerformed
      Credits.setSelectedIndex(loguser);//moves to quiz
    }//GEN-LAST:event_backcreditsbtnActionPerformed

    private void CloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CloseActionPerformed
                JOptionPane.showMessageDialog(this,
                 "Exiting Application...",
                 "Closing",
                  JOptionPane.ERROR_MESSAGE);
         System.exit(0);
    }//GEN-LAST:event_CloseActionPerformed

    private void Close1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Close1ActionPerformed
                 JOptionPane.showMessageDialog(this,
                 "Exiting Application...",
                 "Closing",
                  JOptionPane.ERROR_MESSAGE);
         System.exit(0);
    }//GEN-LAST:event_Close1ActionPerformed

    private void Close2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Close2ActionPerformed
            JOptionPane.showMessageDialog(this,
                 "Exiting Application...",
                 "Closing",
                  JOptionPane.ERROR_MESSAGE);
         System.exit(0);
    }//GEN-LAST:event_Close2ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new mainform().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JRadioButton A1btn;
    private javax.swing.JRadioButton A2btn;
    private javax.swing.JRadioButton A3btn;
    private javax.swing.JRadioButton A4btn;
    private javax.swing.JPanel Adminpane;
    private javax.swing.JButton Backbtn;
    private javax.swing.JButton Close;
    private javax.swing.JButton Close1;
    private javax.swing.JButton Close2;
    private javax.swing.JTabbedPane Credits;
    private javax.swing.JButton Databackbtn;
    private javax.swing.JButton Databtn;
    private javax.swing.JLabel Questionlbl;
    private javax.swing.JScrollPane Scrollpane;
    private javax.swing.JButton Sendbtn;
    private javax.swing.JLabel attemptlbl;
    private javax.swing.JButton backcreditsbtn;
    private javax.swing.JButton btnConfirm;
    private javax.swing.JButton btnGuest;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JButton chatbtn1;
    private javax.swing.JButton chatbtn3;
    private javax.swing.JLabel chatlbl1;
    private javax.swing.JLabel chatlbl2;
    private javax.swing.JLabel chatlbl3;
    private javax.swing.JCheckBox chkShowPassword;
    private javax.swing.JButton creditbtn1;
    private javax.swing.JButton creditbtn2;
    private javax.swing.JButton creditbtn3;
    private javax.swing.JButton creditbtn4;
    private javax.swing.JLabel creditlbl1;
    private javax.swing.JLabel creditlbl2;
    private javax.swing.JLabel creditlbl3;
    private javax.swing.JLabel datelbl1;
    private javax.swing.JLabel datelbl2;
    private javax.swing.JLabel datelbl3;
    private javax.swing.JLabel feedbacklbl;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel login;
    private javax.swing.JPanel mainChartPanel;
    private javax.swing.JLabel q1;
    private javax.swing.JLabel q10;
    private javax.swing.JLabel q11;
    private javax.swing.JLabel q12;
    private javax.swing.JLabel q13;
    private javax.swing.JLabel q14;
    private javax.swing.JLabel q15;
    private javax.swing.JLabel q16;
    private javax.swing.JLabel q17;
    private javax.swing.JLabel q2;
    private javax.swing.JLabel q3;
    private javax.swing.JLabel q4;
    private javax.swing.JLabel q5;
    private javax.swing.JLabel q6;
    private javax.swing.JLabel q7;
    private javax.swing.JLabel q8;
    private javax.swing.JLabel q9;
    private javax.swing.JButton quizconfirmbtn;
    private javax.swing.JLabel quizlbl1;
    private javax.swing.JLabel quizlbl2;
    private javax.swing.JLabel quizlbl3;
    private javax.swing.JButton quizretrybtn;
    private javax.swing.JButton quizstartbtn;
    private javax.swing.JButton quizstartbtn2;
    private javax.swing.JButton quizsubmitbtn;
    private javax.swing.JTextArea recordArea;
    private javax.swing.JLabel resultlbl;
    private javax.swing.JPanel resultpane;
    private javax.swing.JLabel timerlbl;
    private javax.swing.JTextArea txtConversation;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUserInput;
    private javax.swing.JTextField txtUsername;
    private javax.swing.JPanel userpane;
    private javax.swing.JPanel userpane1;
    private javax.swing.JLabel welbl1;
    private javax.swing.JLabel welbl2;
    private javax.swing.JLabel welbl3;
    // End of variables declaration//GEN-END:variables
}
