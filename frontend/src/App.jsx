import React, { Suspense } from 'react'
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom'
import { AuthProvider } from './context/AuthContext'
import Navbar from './components/Navbar'
import ProtectedRoute from './components/ProtectedRoute'
import Loading from './components/Loading'
import toast, { Toaster } from 'react-hot-toast'

// Pages
import Home from './pages/Home'
import Login from './pages/Login'
import Signup from './pages/Signup'
import Problems from './pages/Problems'
import ProblemDetail from './pages/ProblemDetail'
import Profile from './pages/Profile'
import Pricing from './pages/Pricing'
import AdminDashboard from './pages/admin/AdminDashboard'

/**
 * Main App component with routing and global providers.
 * Sets up React Router, Authentication context, and global error handling.
 */
function App() {
  return (
    <Router>
      <AuthProvider>
        <div className="min-h-screen bg-primary text-primary flex flex-col">
          <Navbar />
          <main className="flex-1">
            <Suspense fallback={<Loading />}>
              <Routes>
                {/* Public routes */}
                <Route path="/" element={<Home />} />
                <Route path="/login" element={<Login />} />
                <Route path="/signup" element={<Signup />} />
                <Route path="/problems" element={<Problems />} />
                <Route path="/problems/:slug" element={<ProblemDetail />} />
                <Route path="/profile/:username" element={<Profile />} />
                <Route path="/pricing" element={<Pricing />} />

                {/* Protected routes */}
                <Route
                  path="/admin"
                  element={
                    <ProtectedRoute requiredRole="ADMIN">
                      <AdminDashboard />
                    </ProtectedRoute>
                  }
                />

                {/* Catch all - redirect to home */}
                <Route path="*" element={<Navigate to="/" replace />} />
              </Routes>
            </Suspense>
          </main>

          {/* Global toast notifications */}
          <Toaster
            position="top-right"
            reverseOrder={false}
            toastOptions={{
              duration: 4000,
              style: {
                background: '#111111',
                color: '#ffffff',
                border: '1px solid #333333',
              },
            }}
          />
        </div>
      </AuthProvider>
    </Router>
  )
}

export default App

