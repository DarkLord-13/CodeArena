import React from 'react'

/**
 * Loading component displayed during async operations.
 */
const Loading = () => {
  return (
    <div className="flex items-center justify-center min-h-screen bg-primary">
      <div className="text-center">
        <div className="inline-block">
          <div className="w-12 h-12 border-4 border-accent-orange border-t-transparent rounded-full animate-spin mb-4"></div>
        </div>
        <p className="text-text-secondary">Loading...</p>
      </div>
    </div>
  )
}

export default Loading

