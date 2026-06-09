class Student {

    int rollNo;
    String name;
    int maths;
    int science;
    int english;

    Student(int rollNo, String name, int maths, int science, int english) {
        this.rollNo = rollNo;
        this.name = name;
        this.maths = maths;
        this.science = science;
        this.english = english;
    }

    int getTotal() {
        return maths + science + english;
    }

    double getAverage() {
        return getTotal() / 3.0;
    }
}