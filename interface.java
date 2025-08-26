package ass2;
interface FileExporter {
    String export(String data);
}

class CSVExporter implements FileExporter {
    public String export(String data) {
        return "CSV Format: \"" + data.replace(" ", ",") + "\"";
    }
}

class JSONExporter implements FileExporter {
    public String export(String data) {
        return "{ \"data\": \"" + data + "\" }";
    }
}

public class ExportDemo {
    public static void main(String[] args) {
        String sampleData = "John Doe 30";

        FileExporter csv = new CSVExporter();
        FileExporter json = new JSONExporter();
        System.out.println("HARINI.P");
        System.out.println("2117240070106");
        System.out.println(csv.export(sampleData));
        System.out.println(json.export(sampleData));
    }
}

