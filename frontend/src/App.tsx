import { useState } from "react";
import axios from "axios";

type Task = {
  id: number;
  title: string;
  description: string;
  status: string;
};

function App() {
  const [title, setTitle] = useState("");
  const [tasks, setTasks] = useState<Task[]>([]);

  async function loadTasks() {
    const response = await axios.get<Task[]>("http://localhost:8080/tasks");
    setTasks(response.data);
  }

  async function createTask() {
    if (!title.trim()) {
      return;
    }

    await axios.post("http://localhost:8080/tasks", {
      title,
      description: "",
    });

    setTitle("");
    await loadTasks();
  }

  return (
    <main>
      <h1>Inter Task Manager</h1>

      <input
        value={title}
        placeholder="Task title"
        onChange={(event) => setTitle(event.target.value)}
      />

      <div className="task-actions">
        <button onClick={createTask}>Create</button>
        <button onClick={loadTasks}>Load Tasks</button>
      </div>

      <ul>
        {tasks.map((task) => (
          <li key={task.id}>
            {task.title} - {task.status}
          </li>
        ))}
      </ul>
    </main>
  );
}

export default App;
