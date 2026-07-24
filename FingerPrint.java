import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;

public class FingerPrint {
    private String[][] data;
    private String name;
    private int year;
    private int rows;
    private int cols;

    
    public FingerPrint(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            this.name = br.readLine();
            this.year = Integer.parseInt(br.readLine());
            this.rows = Integer.parseInt(br.readLine());
            this.cols = Integer.parseInt(br.readLine());
            this.data = new String[rows][cols];
            for (int i = 0; i < rows; i++) {
                this.data[i] = br.readLine().split(" ");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    
    public FingerPrint(String[][] data, String name, int year, int rows, int cols) {
        this.data = data;
        this.name = name;
        this.year = year;
        this.rows = rows;
        this.cols = cols;
    }

   
    public int getNumberOfPixels() {
        return rows * cols;
    }

    
    public String toString() {
        return "Fingerprint for: " + name + ". Year Registered: " + year + ". Number of Pixels: " + getNumberOfPixels();
    }

 
    public void getImage() {
        if (data != null) {
            for (String[] row : data) {
                for (String pixel : row) {
                    System.out.print(pixel + " ");
                }
                System.out.println();
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FingerPrint that = (FingerPrint) obj;
        if (year != that.year || rows != that.rows || cols != that.cols || !name.equals(that.name)) {
            return false;
        }
        if (data == null && that.data == null) {
            return true;
        }
        if (data == null || that.data == null) {
            return false;
        }
        if (data.length != that.data.length) {
            return false;
        }
        for (int i = 0; i < data.length; i++) {
            if (data[i].length != that.data[i].length) {
                return false;
            }
            for (int j = 0; j < data[i].length; j++) {
                if (!data[i][j].equals(that.data[i][j])) {
                    return false;
                }
            }
        }
        return true;
    }


    public String[][] getData() {
        return data;
    }

    public void setData(String[][] data) {
        this.data = data;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getRows() {
        return rows;
    }

    public void setRows(int rows) {
        this.rows = rows;
    }

    public int getCols() {
        return cols;
    }

    public void setCols(int cols) {
        this.cols = cols;
    }
}
