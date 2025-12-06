import bottle
import requests
import json

base_url = "http://localhost:8080/tasks"


def list_tasks():
    response=requests.get(f'{base_url}/alltasks')
    tasks=response.json()
    for task in tasks:
        print(f"ID: {task['id']}\nTitle: {task['title']}\nDescription: {task['description']}\nCompleted: {task['completed']}")

def create_Task():
    
    title=input("Enter task title: ")
    description=input("Enter task description: ")
    completed=input("Is the task completed? (yes/no): ").lower()
    completed_bool = True if completed == 'yes' else False
    task_data = {
        "title": title,
        "description": description,
        "completed": completed_bool
    }
    requests.post(base_url, json=task_data)
    print("Task created successfully. id is auto generated.")

def delete_task():
    task_id =input("Enter task ID to delete: (0 to return) ")
    if task_id==0:
        return
    requests.delete(f'{base_url}/{task_id}')
    print("Task deleted successfully.")

def list_incomplete_tasks():
    response=requests.get(f'{base_url}/uncompleted')
    tasks=response.json()
    for task in tasks:
        print(f"ID: {task['id']}\nTitle: {task['title']}\nDescription: {task['description']}\nCompleted: {task['completed']}")

def update_task():
    task_id= input("Enter task ID to update: ")
    choice=input("1)Change Description\n2)CHange Completion Status\n3)Both\n4)Return")
    if choice=='1':
        new_Description=input("Enter new description: ")
        update_data={"description":new_Description}
        requests.patch(f'{base_url}/{task_id}',json=update_data)
    elif choice=='2':
        new_status=input("Is the task completed? (yes/no): ").lower()
        completed_bool = True if new_status == 'yes' else False
        update_data={"completed":completed_bool}
        requests.patch(f'{base_url}/{task_id}',json=update_data)
    elif choice=='3':
        new_Description=input("Enter new description: ")
        new_status=input("Is the task completed? (yes/no): ").lower()
        completed_bool = True if new_status == 'yes' else False
        update_data={"description":new_Description,"completed":completed_bool}
        requests.patch(f'{base_url}/{task_id}',json=update_data)
    elif choice=='4':
        return



def main():
    while True:
        print("\nTask Manager")
        print("1. List Tasks")
        print("2. Create Task")
        print("3. Delete Task")
        print("4. List Incomplete Tasks")
        print("5. Update Task")
        print("6. Exit")
        choice = input("Choose an option: ")

        if choice == '1':
            list_tasks()
        elif choice == '2':
            create_Task()
        elif choice == '3':
            delete_task()
        elif choice == '4':
            list_incomplete_tasks()
        elif choice == '5':
            update_task()
        elif choice == '6':
            break
        else:
            print("Invalid choice. Please try again.")

if __name__ == "__main__":
    main()