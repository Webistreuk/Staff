public class Main {
    static void main() {
        class Programmer {
            String name;
            int age;
            double salary;
            int hoursWorked;

            Programmer(String name, int age, double salary, int hoursWorked) {
                this.name = name;
                this.age = age;
                this.salary = salary;
                this.hoursWorked = hoursWorked;
            }

            void checkOvertime() {
                if (hoursWorked < 40) {
                    System.out.println(name + " может взять подработку");
                }
            }

            void printSalaryLevel(String level) {
                if (level.equalsIgnoreCase("Senior")) {
                    System.out.println(name + " имеет самую большую зп");
                }
            }
        }

        class Accountant {
            String name;
            int age;
            double salary;
            int lastActNumber;

            Accountant(String name, int age, double salary, int lastActNumber) {
                this.name = name;
                this.age = age;
                this.salary = salary;
                this.lastActNumber = lastActNumber;
            }

            void printDuties() {
                System.out.println(name + " занимается расчетом заработной платы и ведением отчетности");
            }

            void checkWorkload(int hoursPerDay) {
                if (hoursPerDay <= 8) {
                    System.out.println("У " + name + " обычная дневная нагрузка");
                } else {
                    System.out.println("У " + name + " высокая нагрузка");
                }
            }
        }

        class Lawyer {
            String name;
            int age;
            double salary;
            String clients;

            Lawyer(String name, int age, double salary, String clients) {
                this.name = name;
                this.age = age;
                this.salary = salary;
                this.clients = clients;
            }

            void printClients() {
                String[] clientsArray = clients.split(",");
                for (String client : clientsArray) {
                    System.out.println("Текущий клиент: " + client.trim());
                }
            }
        }

        Programmer p1 = new Programmer("Иван", 25, 1500, 35);
        Programmer p2 = new Programmer("Петр", 30, 3000, 45);
        p1.checkOvertime();
        p2.printSalaryLevel("Senior");

        Accountant a1 = new Accountant("Анна", 40, 1200, 101);
        Accountant a2 = new Accountant("Ольга", 35, 1100, 102);
        a1.printDuties();
        a2.checkWorkload(9);

        Lawyer l1 = new Lawyer("Сергей", 45, 2000, "Компания А, Компания Б, ИП Иванов");
        l1.printClients();
    }
}