from flask import Flask, render_template, request

app = Flask(__name__)


students = []

@app.route('/')
def home():
    return render_template('home.html', count=len(students))

@app.route('/student', methods=['GET', 'POST'])
def student():
    if request.method == 'POST':
        name = request.form['name']
        age = request.form['age']

        students.append({'name': name.lower(), 'age': age})

        return render_template(
            'result.html',
            name=name,
            age=age,
            count=len(students)
        )
    return render_template('student.html')


@app.route('/students/<name>')
def student_by_name(name):
    for student in students:
        if student['name'] == name.lower():
            return render_template('profile.html', student=student)

    return f"No student found with name {name}"

if __name__ == '__main__':
    app.run(debug=True)
