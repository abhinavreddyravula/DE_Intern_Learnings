from logger_config import setup_logger

logger = setup_logger()

students = {}

def add_student(id, name, marks):
    if id in students:
        logger.warning(f"Student ID {id} already exists")
        return

    students[id] = {"name": name, "marks": marks}
    logger.info(f"Student added: {id}, {name}, {marks}")

def update_marks(id, marks):
    if id not in students:
        logger.error(f"Student ID {id} not found")
        return

    students[id]["marks"] = marks
    logger.info(f"Marks updated for ID {id}: {marks}")

def show_students():
    logger.info("Displaying all students")
    for id, data in students.items():
        print(id, data)

# Sample usage
add_student(1, "Abhinav", 85)
add_student(2, "Rahul", 78)
add_student(1, "Sri", 90)    
update_marks(3, 88)                 
update_marks(2, 82)
show_students()
