import React, { useState } from 'react'
import api from '../../api/axios'
import toast from 'react-hot-toast'
import { generateSlugFromTitle } from '../../utils/helpers'
import { Plus, X } from 'lucide-react'

/**
 * AddProblem component - admin interface for creating new problems.
 */
const AddProblem = () => {
  const [formData, setFormData] = useState({
    title: '',
    slug: '',
    difficulty: 'EASY',
    tags: '',
    description: '',
    constraints: '',
    examples: '',
    hints: '',
    isPremium: false,
  })

  const [testCases, setTestCases] = useState([
    { input: '', expectedOutput: '', isHidden: false },
  ])

  const [starterCodes, setStarterCodes] = useState({
    PYTHON: '',
    JAVASCRIPT: '',
    CPP: '',
    JAVA: '',
  })

  const [isSubmitting, setIsSubmitting] = useState(false)

  const handleFormChange = (e) => {
    const { name, type, checked, value } = e.target
    setFormData((prev) => ({
      ...prev,
      [name]: type === 'checkbox' ? checked : value,
    }))

    // Auto-generate slug from title
    if (name === 'title') {
      setFormData((prev) => ({
        ...prev,
        slug: generateSlugFromTitle(value),
      }))
    }
  }

  const handleTestCaseChange = (index, field, value) => {
    const updated = [...testCases]
    updated[index][field] = value
    setTestCases(updated)
  }

  const addTestCase = () => {
    setTestCases([...testCases, { input: '', expectedOutput: '', isHidden: false }])
  }

  const removeTestCase = (index) => {
    setTestCases(testCases.filter((_, i) => i !== index))
  }

  const handleStarterCodeChange = (language, value) => {
    setStarterCodes((prev) => ({ ...prev, [language]: value }))
  }

  const handleSubmit = async (e) => {
    e.preventDefault()

    if (!formData.title || !formData.description) {
      toast.error('Title and description are required')
      return
    }

    setIsSubmitting(true)
    try {
      // Create problem
      const problemResponse = await api.post('/api/admin/problems', formData)
      const problemId = problemResponse.data.id

      // Add test cases
      for (const testCase of testCases) {
        if (testCase.input && testCase.expectedOutput) {
          await api.post(`/api/admin/problems/${problemId}/testcases`, testCase)
        }
      }

      // Add starter codes
      for (const [language, code] of Object.entries(starterCodes)) {
        if (code.trim()) {
          await api.post(`/api/admin/problems/${problemId}/starter-code`, {
            language,
            code,
          })
        }
      }

      toast.success('Problem created successfully!')

      // Reset form
      setFormData({
        title: '',
        slug: '',
        difficulty: 'EASY',
        tags: '',
        description: '',
        constraints: '',
        examples: '',
        hints: '',
        isPremium: false,
      })
      setTestCases([{ input: '', expectedOutput: '', isHidden: false }])
      setStarterCodes({ PYTHON: '', JAVASCRIPT: '', CPP: '', JAVA: '' })
    } catch (error) {
      toast.error('Failed to create problem')
    } finally {
      setIsSubmitting(false)
    }
  }

  return (
    <form onSubmit={handleSubmit} className="space-y-8">
      {/* Basic Info */}
      <div className="card">
        <h3 className="text-lg font-semibold mb-4">Problem Details</h3>
        <div className="space-y-4">
          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div>
              <label className="block text-sm font-medium mb-2">Title</label>
              <input
                type="text"
                name="title"
                value={formData.title}
                onChange={handleFormChange}
                placeholder="Problem title"
                required
              />
            </div>
            <div>
              <label className="block text-sm font-medium mb-2">Slug</label>
              <input
                type="text"
                name="slug"
                value={formData.slug}
                onChange={handleFormChange}
                placeholder="auto-generated-from-title"
                required
              />
            </div>
          </div>

          <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
            <div>
              <label className="block text-sm font-medium mb-2">Difficulty</label>
              <select
                name="difficulty"
                value={formData.difficulty}
                onChange={handleFormChange}
              >
                <option>EASY</option>
                <option>MEDIUM</option>
                <option>HARD</option>
              </select>
            </div>
            <div>
              <label className="block text-sm font-medium mb-2">Tags</label>
              <input
                type="text"
                name="tags"
                value={formData.tags}
                onChange={handleFormChange}
                placeholder="Array, String, DFS"
              />
            </div>
            <div className="flex items-end">
              <label className="flex items-center gap-2 cursor-pointer">
                <input
                  type="checkbox"
                  name="isPremium"
                  checked={formData.isPremium}
                  onChange={handleFormChange}
                />
                <span className="text-sm font-medium">Premium</span>
              </label>
            </div>
          </div>

          <div>
            <label className="block text-sm font-medium mb-2">Description</label>
            <textarea
              name="description"
              value={formData.description}
              onChange={handleFormChange}
              placeholder="Problem description (markdown)"
              rows="6"
              required
            />
          </div>

          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div>
              <label className="block text-sm font-medium mb-2">Constraints</label>
              <textarea
                name="constraints"
                value={formData.constraints}
                onChange={handleFormChange}
                placeholder="Constraints (markdown)"
                rows="4"
              />
            </div>
            <div>
              <label className="block text-sm font-medium mb-2">Hints</label>
              <textarea
                name="hints"
                value={formData.hints}
                onChange={handleFormChange}
                placeholder="Hints (JSON array)"
                rows="4"
              />
            </div>
          </div>

          <div>
            <label className="block text-sm font-medium mb-2">Examples</label>
            <textarea
              name="examples"
              value={formData.examples}
              onChange={handleFormChange}
              placeholder="Examples (JSON array)"
              rows="4"
            />
          </div>
        </div>
      </div>

      {/* Test Cases */}
      <div className="card">
        <h3 className="text-lg font-semibold mb-4">Test Cases</h3>
        <div className="space-y-4">
          {testCases.map((testCase, index) => (
            <div key={index} className="p-4 bg-tertiary rounded border border-bg-elevated space-y-3">
              <div className="flex justify-between items-center">
                <span className="font-semibold">Test Case {index + 1}</span>
                {testCases.length > 1 && (
                  <button
                    type="button"
                    onClick={() => removeTestCase(index)}
                    className="text-accent-red hover:opacity-80"
                  >
                    <X size={20} />
                  </button>
                )}
              </div>

              <div className="grid grid-cols-1 md:grid-cols-2 gap-3">
                <div>
                  <label className="text-sm text-text-secondary">Input</label>
                  <textarea
                    value={testCase.input}
                    onChange={(e) => handleTestCaseChange(index, 'input', e.target.value)}
                    placeholder="Input"
                    rows="3"
                    className="w-full"
                  />
                </div>
                <div>
                  <label className="text-sm text-text-secondary">Expected Output</label>
                  <textarea
                    value={testCase.expectedOutput}
                    onChange={(e) => handleTestCaseChange(index, 'expectedOutput', e.target.value)}
                    placeholder="Expected output"
                    rows="3"
                    className="w-full"
                  />
                </div>
              </div>

              <label className="flex items-center gap-2 cursor-pointer">
                <input
                  type="checkbox"
                  checked={testCase.isHidden}
                  onChange={(e) => handleTestCaseChange(index, 'isHidden', e.target.checked)}
                />
                <span className="text-sm text-text-secondary">Hidden test case</span>
              </label>
            </div>
          ))}

          <button
            type="button"
            onClick={addTestCase}
            className="btn btn-secondary w-full flex items-center justify-center gap-2"
          >
            <Plus size={18} />
            Add Test Case
          </button>
        </div>
      </div>

      {/* Starter Codes */}
      <div className="card">
        <h3 className="text-lg font-semibold mb-4">Starter Code</h3>
        <div className="space-y-4">
          {Object.keys(starterCodes).map((language) => (
            <div key={language}>
              <label className="block text-sm font-medium mb-2">{language}</label>
              <textarea
                value={starterCodes[language]}
                onChange={(e) => handleStarterCodeChange(language, e.target.value)}
                placeholder={`Starter code for ${language}`}
                rows="4"
              />
            </div>
          ))}
        </div>
      </div>

      {/* Submit */}
      <button
        type="submit"
        disabled={isSubmitting}
        className="w-full btn btn-primary py-3 disabled:opacity-50 disabled:cursor-not-allowed"
      >
        {isSubmitting ? 'Creating problem...' : 'Create Problem'}
      </button>
    </form>
  )
}

export default AddProblem

