public class Main {
    public static void main(String[] args) {
        System.out.println("Task1");
        int i = 256898;
        byte b = 3;
        short s = 4352;
        long l = 567834L;
        float f = 3.456f;
        double d = 35.98463763;
        System.out.println("Значение переменной i с типом int равно " + i);
        System.out.println("Значение переменной с b типом byte равно " + b);
        System.out.println("Значение переменной с s типом short равно " + s);
        System.out.println("Значение переменной с l типом long равно " + l);
        System.out.println("Значение переменной с f типом float равно " + f);
        System.out.println("Значение переменной с d типом double равно " + d);

        System.out.println();
        System.out.println("Task2");
        float f1 = 27.12f;
        long l1 = 98767896549L;
        double d1 = 2.786;
        short s1 = 569;
        short s12 = -159;
        short s13 = 27897;
        byte b1 = 67;
        System.out.println("Значение переменной f1 с типом float равно " + f1);
        System.out.println("Значение переменной l1 с типом long равно " + l1);
        System.out.println("Значение переменной d1 с типом double равно " + d1);
        System.out.println("Значение переменной s1 с типом short равно " + s1);
        System.out.println("Значение переменной s12 с типом short равно " + s12);
        System.out.println("Значение переменной s13 с типом short равно " + s13);
        System.out.println("Значение переменной b1 с типом byte равно " + b1);
        System.out.println();


        System.out.println("Task3");
        byte classLP = 23;
        byte classAS = 27;
        byte classEA = 30;
        int totalStudents = (classLP + classAS + classEA);
        short balancePaper = 480;
        int paperOneStudent = balancePaper / totalStudents;
        System.out.println("Каждый студент получит по " + paperOneStudent + " листов бумаги.");
        System.out.println();


        System.out.println("Task4");
        byte productionMinute = 16/2;
        System.out.println("За 20 минут машина произвела " + productionMinute * 20 + " штук бутылок.");
        System.out.println("За сутки машина произвела " + productionMinute * 60 * 24 + " штук бутылок.");
        System.out.println("За три дня машина произвела " + productionMinute * 60 * 24 * 3 + " штук бутылок.");
        System.out.println("За месяц машина произвела " + productionMinute * 60 * 24 * 30 + " штук бутылок.");
        System.out.println();


        System.out.println("Task5");
        byte totalBank = 120;
        byte witeBankOneClass = 2;
        byte brownBankOneClass = 4;
        byte totalClass = (byte) (totalBank / (witeBankOneClass + brownBankOneClass));
        byte witeBankTotalClass = (byte)(totalClass * witeBankOneClass);
        byte brownBanktotalClass = (byte)(totalClass * brownBankOneClass);
        System.out.println("В школе " + totalClass + " классов. На покраску одного класса требуется " + witeBankTotalClass + " банок белой краски и " + brownBanktotalClass + " банок коричневой краски.");
        System.out.println();


        System.out.println("Task6");
        byte banana = 80;
        byte milk100 = 105;
        byte eggRaw = 70;
        byte iceCream = 100;
        short weightCoctailG = (short)((banana * 5) + (milk100 * 2) + ( eggRaw * 4) + (iceCream * 2));
        int grPerKg = 1000;
        float weightCoctailKg = weightCoctailG / (float)grPerKg;
        System.out.println("Вес спортзавтрака получился " + weightCoctailG + " грамм или " + weightCoctailKg + " киллограм");
        System.out.println();


        System.out.println("Task7");
        short excessWeight = 7000;
        short slowMethod = 250;
        short fastMethod = 500;
        int slowWeightLoss = (excessWeight / slowMethod);
        int fastWeightLoss = (excessWeight / fastMethod);
        short averageWeightLoss = (short) ((slowWeightLoss + fastWeightLoss)/2);
        System.out.println("Если сбрасывать каждый день по " + slowMethod + " грамм, то похудеть можно за " + slowWeightLoss + " дней");
        System.out.println("Если сбрасывать каждый день по " + fastMethod + " грамм, то похудеть можно за " + fastWeightLoss + " дней");
        System.out.println("Если сбрасывать каждый день в среднем от" + slowMethod + " грамм до " + fastMethod + "грамм, то похудеть можно за " + averageWeightLoss +" дней");
        System.out.println();

        System.out.println("Task8");
        int mashaSalary = 67760;
        int denisSalary = 83690;
        int kristinaSalary = 76230;
        double kfPromotion = 1.10;
        int mashaNewSalary = (int)(mashaSalary * kfPromotion);
        int denisNewSalary = (int)(denisSalary * kfPromotion);
        int kristinaNewSalary = (int)(kristinaSalary * kfPromotion);
        int differenceMasha = (mashaNewSalary - mashaSalary) * 12;
        int differenceDenis = (denisNewSalary - denisSalary) * 12;
        int differenceKristina = (kristinaNewSalary - kristinaSalary) * 12;
        System.out.println("Маша теперь получает " + mashaNewSalary + " рублей. Годовой доход вырос на " + differenceMasha + " рублей.");
        System.out.println("Денис теперь получает " + denisNewSalary + " рублей. Годовой доход вырос на " + differenceDenis + " рублей.");
        System.out.println("Кристина теперь получает " + kristinaNewSalary + " рублей. Годовой доход вырос на " + differenceKristina + " рублей.");
    }
}