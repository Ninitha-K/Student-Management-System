from django.shortcuts import render, redirect
from .models import Student
from django.db.models import Q

def home(request):

    query = request.GET.get('search')

    if query:

        students = Student.objects.filter(
            Q(name__icontains=query) |
            Q(roll_no__icontains=query)
        )

    else:

        students = Student.objects.all()

    return render(
        request,
        'home.html',
        {'students': students}
    )


def add_student(request):

    if request.method == 'POST':

        Student.objects.create(
            roll_no=request.POST['roll_no'],
            name=request.POST['name'],
            maths=request.POST['maths'],
            science=request.POST['science'],
            english=request.POST['english']
        )

        return redirect('/')

    return render(request, 'add_student.html')


def update_student(request, id):

    student = Student.objects.get(id=id)

    if request.method == 'POST':

        student.roll_no = request.POST['roll_no']
        student.name = request.POST['name']
        student.maths = request.POST['maths']
        student.science = request.POST['science']
        student.english = request.POST['english']

        student.save()

        return redirect('/')

    return render(
        request,
        'update_student.html',
        {'student': student}
    )


def delete_student(request, id):

    student = Student.objects.get(id=id)

    student.delete()

    return redirect('/')