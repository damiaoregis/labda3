import model.entities.Employee;
void main() {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);
    IO.print("Enter full file path: ");
    String path = sc.nextLine();
    try (BufferedReader br = new BufferedReader(new FileReader(path))) {
        List<Employee> list = new ArrayList<>();

        String line = br.readLine();
        while (line != null) {
            String[] fields = line.split(",");
            list.add(new Employee(fields[0],fields[1], Double.parseDouble(fields[2])));
            line = br.readLine();
        }

        IO.print("Enter salary: ");
        double salary = sc.nextDouble();

        Comparator<String> comp = (s1, s2) -> s1.compareTo(s2);

        List<String> emails = list.stream().filter(e -> e.getSalary() > salary )
                .map(e -> e.getEmail())
                .sorted(comp).
                collect(Collectors.toList());
        emails.forEach(IO::println);

    } catch (IOException e) {
        System.out.println("Error: " + e.getMessage());
    }
}
