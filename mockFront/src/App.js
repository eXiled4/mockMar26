import React, { useEffect, useState } from 'react'

// Base API URL
const API = 'http://localhost:8080/api/v1/tasks'

export default function App() {
  const [tasks, setTasks] = useState([]) // list of tasks
  const [loading, setLoading] = useState(false)

  // form state for creating a task
  const [title, setTitle] = useState('')
  const [description, setDescription] = useState('')

  // editing state (id of task being edited)
  const [editingId, setEditingId] = useState(null)
  const [editingTitle, setEditingTitle] = useState('')
  const [editingDescription, setEditingDescription] = useState('')
  const [editingCompleted, setEditingCompleted] = useState(false)

  // Fetch tasks from API
  async function fetchTasks() {
    setLoading(true)
    try {
      const res = await fetch(API)
      if (!res.ok) throw new Error('Failed to fetch')
      const data = await res.json()
      setTasks(Array.isArray(data) ? data : [])
    } catch (err) {
      console.error(err)
      setTasks([])
    } finally {
      setLoading(false)
    }
  }

  // initial load
  useEffect(() => {
    fetchTasks()
  }, [])

  // Create task
  async function handleCreate(e) {
    e.preventDefault()
    if (!title.trim()) return
    const payload = { title: title.trim(), description: description.trim(), completed: false }
    try {
      const res = await fetch(API, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload)
      })
      if (!res.ok) throw new Error('Create failed')
      setTitle('')
      setDescription('')
      fetchTasks()
    } catch (err) {
      console.error(err)
    }
  }

  // Delete task
  async function handleDelete(id) {
    try {
      const res = await fetch(`${API}/${id}`, { method: 'DELETE' })
      if (!res.ok) throw new Error('Delete failed')
      setTasks(prev => prev.filter(t => t.id !== id))
    } catch (err) {
      console.error(err)
      fetchTasks()
    }
  }

  // Toggle completed
  async function toggleCompleted(task) {
    try {
      const res = await fetch(`${API}/${task.id}`, {
        method: 'PATCH',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ completed: !task.completed })
      })
      if (!res.ok) throw new Error('Toggle failed')
      setTasks(prev => prev.map(t => (t.id === task.id ? { ...t, completed: !t.completed } : t)))
    } catch (err) {
      console.error(err)
      fetchTasks()
    }
  }

  // Start editing a task
  function startEdit(task) {
    setEditingId(task.id)
    setEditingTitle(task.title || '')
    setEditingDescription(task.description || '')
    setEditingCompleted(!!task.completed)
  }

  // Cancel editing
  function cancelEdit() {
    setEditingId(null)
    setEditingTitle('')
    setEditingDescription('')
  }

  // Save edits
  async function saveEdit(e) {
    e.preventDefault()
    if (editingId == null) return
    try {
      const res = await fetch(`${API}/${editingId}`, {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
          title: editingTitle.trim(),
          description: editingDescription.trim(),
          completed: !!editingCompleted
        })
      })
      if (!res.ok) throw new Error('Update failed')
      cancelEdit()
      fetchTasks()
    } catch (err) {
      console.error(err)
    }
  }

  return (
    <div className="app">
      <header>
        <h1>Tasks</h1>
      </header>

      <section className="create">
        <h2>Create Task</h2>
        <form onSubmit={handleCreate} className="form">
          <input
            placeholder="Title"
            value={title}
            onChange={e => setTitle(e.target.value)}
          />
          <input
            placeholder="Description"
            value={description}
            onChange={e => setDescription(e.target.value)}
          />
          <button type="submit">Add</button>
        </form>
      </section>

      <section className="list">
        <h2>All Tasks</h2>
        {loading ? (
          <div>Loading...</div>
        ) : tasks.length === 0 ? (
          <div>No tasks</div>
        ) : (
          <ul>
            {tasks.map(task => (
              <li key={task.id} className={task.completed ? 'completed' : ''}>
                <label className="task-line">
                  <input
                    type="checkbox"
                    checked={!!task.completed}
                    onChange={() => toggleCompleted(task)}
                  />

                  {editingId === task.id ? (
                    // inline edit form
                    <form onSubmit={saveEdit} className="edit-form">
                      <input value={editingTitle} onChange={e => setEditingTitle(e.target.value)} />
                      <input value={editingDescription} onChange={e => setEditingDescription(e.target.value)} />
                      <button type="submit">Save</button>
                      <button type="button" onClick={cancelEdit}>Cancel</button>
                    </form>
                  ) : (
                    // display mode
                    <>
                      <div className="task-text">
                        <strong>{task.title}</strong>
                        <div className="desc">{task.description}</div>
                      </div>
                      <div className="actions">
                        <button onClick={() => startEdit(task)}>Edit</button>
                        <button onClick={() => handleDelete(task.id)}>Delete</button>
                      </div>
                    </>
                  )}
                </label>
              </li>
            ))}
          </ul>
        )}
      </section>

      <footer>
        <small>Minimal React frontend consuming REST API</small>
      </footer>
    </div>
  )
}
