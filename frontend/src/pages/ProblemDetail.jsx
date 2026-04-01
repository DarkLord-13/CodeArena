import React, { useState, useEffect } from 'react'
import { useParams, useNavigate } from 'react-router-dom'
import Editor from '@monaco-editor/react'
import api from '../api/axios'
import { useAuth } from '../context/AuthContext'
import toast from 'react-hot-toast'
import { LANGUAGES, STARTER_CODE } from '../utils/constants'
import { ChevronDown, Send, Play } from 'lucide-react'
import ReactMarkdown from 'react-markdown'

/**
 * ProblemDetail page - full problem editor with code execution.
 * Split layout: problem description on left, code editor on right.
 */
const ProblemDetail = () => {
  const { slug } = useParams()
  const { isAuthenticated, user } = useAuth()
  const navigate = useNavigate()

  const [problem, setProblem] = useState(null)
  const [loading, setLoading] = useState(true)
  const [language, setLanguage] = useState('PYTHON')
  const [code, setCode] = useState('')
  const [result, setResult] = useState(null)
  const [isExecuting, setIsExecuting] = useState(false)
  const [activeTab, setActiveTab] = useState('description')
  const [editorHeight, setEditorHeight] = useState(400)

  useEffect(() => {
    const fetchProblem = async () => {
      try {
        const response = await api.get(`/api/problems/${slug}`)
        setProblem(response.data)

        // Fetch starter code if authenticated
        if (isAuthenticated) {
          try {
            const starterResponse = await api.get(
              `/api/problems/${slug}/starter-code?language=${language}`
            )
            setCode(starterResponse.data.code || STARTER_CODE[language])
          } catch {
            setCode(STARTER_CODE[language])
          }
        } else {
          setCode(STARTER_CODE[language])
        }
      } catch (error) {
        toast.error('Failed to load problem')
        navigate('/problems')
      } finally {
        setLoading(false)
      }
    }

    fetchProblem()
  }, [slug, language, isAuthenticated, navigate])

  const handleRun = async () => {
    if (!isAuthenticated) {
      toast.error('Please login to run code')
      navigate('/login')
      return
    }

    setIsExecuting(true)
    try {
      const response = await api.post('/api/submissions/run', {
        problemSlug: slug,
        code,
        language,
      })
      setResult(response.data)
      setActiveTab('console')
    } catch (error) {
      toast.error('Failed to execute code')
    } finally {
      setIsExecuting(false)
    }
  }

  const handleSubmit = async () => {
    if (!isAuthenticated) {
      toast.error('Please login to submit')
      navigate('/login')
      return
    }

    setIsExecuting(true)
    try {
      const response = await api.post('/api/submissions/submit', {
        problemSlug: slug,
        code,
        language,
      })
      setResult(response.data)
      setActiveTab('console')

      if (response.data.verdict === 'ACCEPTED') {
        toast.success('Accepted! Great job!')
      } else {
        toast.error(`${response.data.verdict}`)
      }
    } catch (error) {
      toast.error('Failed to submit code')
    } finally {
      setIsExecuting(false)
    }
  }

  if (loading) {
    return (
      <div className="min-h-screen flex items-center justify-center bg-primary">
        <p className="text-text-secondary">Loading problem...</p>
      </div>
    )
  }

  if (!problem) {
    return (
      <div className="min-h-screen flex items-center justify-center bg-primary">
        <p className="text-text-secondary">Problem not found</p>
      </div>
    )
  }

  const getDifficultyColor = (diff) => {
    switch (diff) {
      case 'EASY': return 'text-green-400'
      case 'MEDIUM': return 'text-orange-400'
      case 'HARD': return 'text-red-400'
      default: return 'text-gray-400'
    }
  }

  return (
    <div className="min-h-screen bg-primary flex flex-col md:flex-row">
      {/* Left Panel - Problem Description */}
      <div className="w-full md:w-2/5 bg-secondary border-r border-bg-elevated overflow-y-auto max-h-screen">
        <div className="p-6 space-y-6">
          {/* Title and Metadata */}
          <div>
            <h1 className="text-3xl font-bold mb-3">{problem.title}</h1>
            <div className="flex gap-2 flex-wrap">
              <span className={`badge ${
                problem.difficulty === 'EASY' ? 'bg-green-900 text-green-200' :
                problem.difficulty === 'MEDIUM' ? 'bg-orange-900 text-orange-200' :
                'bg-red-900 text-red-200'
              }`}>
                {problem.difficulty}
              </span>
              {problem.isPremium && (
                <span className="badge bg-blue-900 text-blue-200">Premium</span>
              )}
            </div>
          </div>

          {/* Tabs */}
          <div className="flex gap-4 border-b border-bg-elevated">
            <button
              onClick={() => setActiveTab('description')}
              className={`pb-2 font-semibold ${
                activeTab === 'description'
                  ? 'border-b-2 border-accent-orange text-primary'
                  : 'text-text-secondary'
              }`}
            >
              Description
            </button>
          </div>

          {/* Description */}
          {activeTab === 'description' && (
            <div className="prose prose-invert max-w-none">
              <ReactMarkdown>{problem.description || ''}</ReactMarkdown>

              {problem.constraints && (
                <div className="mt-6">
                  <h3 className="text-lg font-semibold mb-2">Constraints</h3>
                  <ReactMarkdown>{problem.constraints}</ReactMarkdown>
                </div>
              )}

              {problem.examples && (
                <div className="mt-6">
                  <h3 className="text-lg font-semibold mb-2">Examples</h3>
                  <ReactMarkdown>{problem.examples}</ReactMarkdown>
                </div>
              )}

              {problem.hints && (
                <div className="mt-6">
                  <h3 className="text-lg font-semibold mb-2">Hints</h3>
                  <ReactMarkdown>{problem.hints}</ReactMarkdown>
                </div>
              )}
            </div>
          )}
        </div>
      </div>

      {/* Right Panel - Code Editor */}
      <div className="w-full md:w-3/5 flex flex-col bg-primary">
        {/* Language Selector */}
        <div className="bg-secondary border-b border-bg-elevated p-4 flex justify-between items-center">
          <select
            value={language}
            onChange={(e) => setLanguage(e.target.value)}
            className="bg-tertiary border border-bg-elevated px-3 py-2 rounded"
          >
            {LANGUAGES.map((lang) => (
              <option key={lang} value={lang}>
                {lang}
              </option>
            ))}
          </select>

          <div className="flex gap-2">
            <button
              onClick={handleRun}
              disabled={isExecuting || !isAuthenticated}
              className="btn btn-success disabled:opacity-50 disabled:cursor-not-allowed flex items-center gap-2"
            >
              <Play size={18} />
              Run
            </button>
            <button
              onClick={handleSubmit}
              disabled={isExecuting || !isAuthenticated}
              className="btn btn-primary disabled:opacity-50 disabled:cursor-not-allowed flex items-center gap-2"
            >
              <Send size={18} />
              Submit
            </button>
          </div>
        </div>

        {/* Editor */}
        <div className="flex-1 border-b border-bg-elevated">
          <Editor
            height="100%"
            language={LANGUAGES.includes(language) ? language.toLowerCase() : 'python'}
            value={code}
            onChange={(value) => setCode(value || '')}
            theme="vs-dark"
            options={{
              minimap: { enabled: false },
              fontSize: 14,
              fontFamily: 'Monaco, monospace',
              automaticLayout: true,
            }}
          />
        </div>

        {/* Result Panel */}
        {result && (
          <div className="bg-secondary border-t border-bg-elevated p-4 max-h-1/3 overflow-y-auto">
            <div className="mb-4">
              <div className="flex justify-between items-center mb-2">
                <h3 className="font-semibold text-lg">Result</h3>
                <span className={`badge ${
                  result.verdict === 'ACCEPTED' ? 'bg-green-900 text-green-200' :
                  result.verdict === 'PENDING' ? 'bg-gray-900 text-gray-200' :
                  'bg-red-900 text-red-200'
                }`}>
                  {result.verdict}
                </span>
              </div>

              {result.verdict === 'ACCEPTED' && (
                <p className="text-green-400 mb-2">✓ All test cases passed!</p>
              )}

              {result.passedTestCases !== undefined && (
                <p className="text-text-secondary mb-2">
                  {result.passedTestCases} / {result.totalTestCases} test cases passed
                </p>
              )}

              {result.runtime !== undefined && (
                <p className="text-text-secondary">Runtime: {result.runtime}ms</p>
              )}

              {result.errorMessage && (
                <div className="mt-3 p-2 bg-red-900 bg-opacity-30 text-red-200 rounded text-sm">
                  {result.errorMessage}
                </div>
              )}
            </div>
          </div>
        )}
      </div>
    </div>
  )
}

export default ProblemDetail

