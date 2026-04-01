import React, { useState } from 'react'
import { Link, useNavigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'
import { Menu, X, LogOut, Settings } from 'lucide-react'

/**
 * Navbar component displayed on all pages.
 * Shows logo, navigation links, and user menu.
 */
const Navbar = () => {
  const { isAuthenticated, user, logout } = useAuth()
  const navigate = useNavigate()
  const [menuOpen, setMenuOpen] = useState(false)

  const handleLogout = () => {
    logout()
    navigate('/')
    setMenuOpen(false)
  }

  return (
    <nav className="bg-secondary border-b border-bg-elevated sticky top-0 z-50">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div className="flex justify-between items-center h-16">
          {/* Logo */}
          <Link to="/" className="flex items-center space-x-2 font-bold text-xl text-accent-orange">
            <span>⚙️</span>
            <span>CodeArena</span>
          </Link>

          {/* Desktop Menu */}
          <div className="hidden md:flex items-center space-x-8">
            <Link to="/problems" className="text-text-secondary hover:text-primary transition">
              Problems
            </Link>
            <Link to="/pricing" className="text-text-secondary hover:text-primary transition">
              Pricing
            </Link>

            {isAuthenticated ? (
              <div className="flex items-center space-x-4">
                {user?.role === 'ADMIN' && (
                  <Link
                    to="/admin"
                    className="text-text-secondary hover:text-accent-orange transition"
                  >
                    Admin
                  </Link>
                )}
                <Link
                  to={`/profile/${user?.username}`}
                  className="text-text-secondary hover:text-primary transition"
                >
                  {user?.username}
                </Link>
                <button
                  onClick={handleLogout}
                  className="btn btn-secondary text-sm"
                >
                  Logout
                </button>
              </div>
            ) : (
              <div className="flex items-center space-x-4">
                <Link to="/login" className="btn btn-secondary text-sm">
                  Login
                </Link>
                <Link to="/signup" className="btn btn-primary text-sm">
                  Sign Up
                </Link>
              </div>
            )}
          </div>

          {/* Mobile Menu Toggle */}
          <button
            className="md:hidden"
            onClick={() => setMenuOpen(!menuOpen)}
          >
            {menuOpen ? <X size={24} /> : <Menu size={24} />}
          </button>
        </div>

        {/* Mobile Menu */}
        {menuOpen && (
          <div className="md:hidden pb-4 space-y-2">
            <Link
              to="/problems"
              className="block px-4 py-2 text-text-secondary hover:text-primary hover:bg-bg-tertiary rounded"
              onClick={() => setMenuOpen(false)}
            >
              Problems
            </Link>
            <Link
              to="/pricing"
              className="block px-4 py-2 text-text-secondary hover:text-primary hover:bg-bg-tertiary rounded"
              onClick={() => setMenuOpen(false)}
            >
              Pricing
            </Link>

            {isAuthenticated ? (
              <>
                {user?.role === 'ADMIN' && (
                  <Link
                    to="/admin"
                    className="block px-4 py-2 text-text-secondary hover:text-accent-orange hover:bg-bg-tertiary rounded"
                    onClick={() => setMenuOpen(false)}
                  >
                    Admin
                  </Link>
                )}
                <Link
                  to={`/profile/${user?.username}`}
                  className="block px-4 py-2 text-text-secondary hover:text-primary hover:bg-bg-tertiary rounded"
                  onClick={() => setMenuOpen(false)}
                >
                  Profile
                </Link>
                <button
                  onClick={handleLogout}
                  className="w-full text-left px-4 py-2 text-text-secondary hover:text-accent-red hover:bg-bg-tertiary rounded flex items-center space-x-2"
                >
                  <LogOut size={18} />
                  <span>Logout</span>
                </button>
              </>
            ) : (
              <>
                <Link
                  to="/login"
                  className="block px-4 py-2 text-text-secondary hover:text-primary hover:bg-bg-tertiary rounded"
                  onClick={() => setMenuOpen(false)}
                >
                  Login
                </Link>
                <Link
                  to="/signup"
                  className="block px-4 py-2 bg-accent-orange text-white rounded hover:bg-orange-500"
                  onClick={() => setMenuOpen(false)}
                >
                  Sign Up
                </Link>
              </>
            )}
          </div>
        )}
      </div>
    </nav>
  )
}

export default Navbar

