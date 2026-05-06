import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api/tasks';

const TaskService = {
  getAllTasks: () => {
    return axios.get(API_BASE_URL);
  },
  
  createTask: (task) => {
    return axios.post(API_BASE_URL, task);
  },
  
  deleteTask: (id) => {
    return axios.delete(`${API_BASE_URL}/${id}`);
  }
};

export default TaskService;
