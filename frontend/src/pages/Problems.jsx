import React, { useState, useEffect } from 'react'
import { Link } from 'react-router-dom'
import api from '../api/axios'
import toast from 'react-hot-toast'
import { DIFFICULTY_COLORS } from '../utils/constants'
import { Search, Filter } from 'lucide-react'

/**
 * Problems page - lists all coding problems with filtering and pagination.
 */
const Problems = () => {
  const [problems, setProblems] = useState([])
  const [isLoading, setIsLoading] = useState(true)
  const [page, setPage] = useState(0)
  const [difficulty, setDifficulty] = useState('')
  const [searchTerm, setSearchTerm] = useState('')
  const [totalPages, setTotalPages] = useState(0)

  const fetchProblems = async () => {
    setIsLoading(true)
    try {
      const response = await api.get('/api/problems', {
        params: {
          page,
          size: 20,
          difficulty: difficulty || undefined,
          search: searchTerm || undefined,
        },
      })
      setProblems(response.data.content || [])
      setTotalPages(response.data.totalPages || 0)
    } catch (error) {
      toast.error('Failed to load problems')
    } finally {
      setIsLoading(false)
    }
  }

  useEffect(() => {
    fetchProblems()
  }, [page, difficulty, searchTerm])

  const getDifficultyBadge = (difficulty) => {
    const colors = {
      EASY: 'bg-green-900 text-green-200',
      MEDIUM: 'bg-orange-900 text-orange-200',
      HARD: 'bg-red-900 text-red-200',
    }
    return colors[difficulty] || 'bg-gray-900 text-gray-200'
  }

  return (
    <div className="min-h-screen bg-primary py-8 px-4">
      <div className="max-w-7xl mx-auto">
        <h1 className="text-4xl font-bold mb-8">Coding Problems</h1>

        {/* Filter Section */}
        <div className="card mb-8 space-y-4">
          <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
            {/* Search */}
            <div className="relative md:col-span-2">
              <Search className="absolute left-3 top-3 text-text-secondary" size={20} />
              <input
                type="text"
                placeholder="Search problems..."
                value={searchTerm}
                onChange={(e) => {
                  setSearchTerm(e.target.value)
                  setPage(0)
                }}
                className="w-full pl-10"
              />
            </div>

            {/* Difficulty Filter */}
            <select
              value={difficulty}
              onChange={(e) => {
                setDifficulty(e.target.value)
                setPage(0)
              }}
              className="w-full"
            >
              <option value="">All Difficulties</option>
              <option value="EASY">Easy</option>
              <option value="MEDIUM">Medium</option>
              <option value="HARD">Hard</option>
            </select>
          </div>
        </div>

        {/* Problems Table */}
        {isLoading ? (
          <div className="text-center py-12">
            <p className="text-text-secondary">Loading problems...</p>
          </div>
        ) : problems.length === 0 ? (
          <div className="text-center py-12">
            <p className="text-text-secondary">No problems found</p>
          </div>
        ) : (
          <div className="overflow-x-auto">
            <table className="w-full">
              <thead>
                <tr className="border-b border-bg-elevated">
                  <th className="text-left py-4 px-4 text-text-secondary font-semibold">#</th>
                  <th className="text-left py-4 px-4 text-text-secondary font-semibold">Title</th>
                  <th className="text-left py-4 px-4 text-text-secondary font-semibold">Difficulty</th>
                  <th className="text-left py-4 px-4 text-text-secondary font-semibold">Acceptance</th>
                </tr>
              </thead>
              <tbody>
                {problems.map((problem, index) => (
                  <tr
                    key={problem.id}
                    className="border-b border-bg-elevated hover:bg-bg-tertiary transition-colors"
                  >
                    <td className="py-4 px-4 text-text-secondary">{(page * 20) + index + 1}</td>
                    <td className="py-4 px-4">
                      <Link
                        to={`/problems/${problem.slug}`}
                        className="text-accent-orange hover:underline flex items-center gap-2"
                      >
                        {problem.isPremium && <span>🔒</span>}
                        {problem.title}
                      </Link>
                    </td>
                    <td className="py-4 px-4">
                      <span className={`badge ${getDifficultyBadge(problem.difficulty)}`}>
                        {problem.difficulty}
                      </span>
                    </td>
                    <td className="py-4 px-4 text-text-secondary">
                      {problem.acceptanceRate?.toFixed(1)}%
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}

        {/* Pagination */}
        {totalPages > 1 && (
          <div className="flex justify-center items-center gap-4 mt-8">
            <button
              onClick={() => setPage(Math.max(0, page - 1))}
              disabled={page === 0}
              className="btn btn-secondary disabled:opacity-50 disabled:cursor-not-allowed"
            >
              Previous
            </button>
            <span className="text-text-secondary">
              Page {page + 1} of {totalPages}
            </span>
            <button
              onClick={() => setPage(Math.min(totalPages - 1, page + 1))}
              disabled={page === totalPages - 1}
              className="btn btn-secondary disabled:opacity-50 disabled:cursor-not-allowed"
            >
              Next
            </button>
          </div>
        )}
      </div>
    </div>
  )
}

export default Problems

