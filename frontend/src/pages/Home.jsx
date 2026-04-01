import React from 'react'
import { Link } from 'react-router-dom'
import { Code2, Brain, Zap } from 'lucide-react'

/**
 * Home page - landing page with platform overview and CTAs.
 */
const Home = () => {
  return (
    <div className="bg-primary text-primary">
      {/* Hero Section */}
      <section className="min-h-screen flex items-center justify-center px-4 py-20 bg-gradient-to-b from-secondary to-primary">
        <div className="max-w-4xl mx-auto text-center">
          <h1 className="text-5xl md:text-6xl font-bold mb-6 text-accent-orange">
            Master Coding Interviews
          </h1>
          <p className="text-xl text-text-secondary mb-8 max-w-2xl mx-auto">
            Practice real interview questions, get AI-powered hints, and benchmark yourself against thousands of developers.
          </p>
          <div className="flex flex-col sm:flex-row gap-4 justify-center">
            <Link
              to="/problems"
              className="btn btn-primary px-8 py-3 text-lg"
            >
              Start Solving
            </Link>
            <Link
              to="/signup"
              className="btn btn-secondary px-8 py-3 text-lg"
            >
              Sign Up Free
            </Link>
          </div>
        </div>
      </section>

      {/* Stats Section */}
      <section className="py-16 px-4 bg-secondary border-y border-bg-elevated">
        <div className="max-w-6xl mx-auto grid grid-cols-1 md:grid-cols-3 gap-8 text-center">
          <div>
            <div className="text-4xl font-bold text-accent-orange mb-2">20+</div>
            <p className="text-text-secondary">Coding Problems</p>
          </div>
          <div>
            <div className="text-4xl font-bold text-accent-green mb-2">4</div>
            <p className="text-text-secondary">Programming Languages</p>
          </div>
          <div>
            <div className="text-4xl font-bold text-accent-blue mb-2">AI</div>
            <p className="text-text-secondary">Powered Explanations</p>
          </div>
        </div>
      </section>

      {/* Features Section */}
      <section className="py-20 px-4">
        <div className="max-w-6xl mx-auto">
          <h2 className="text-3xl font-bold text-center mb-16">Why Choose CodeArena?</h2>
          <div className="grid grid-cols-1 md:grid-cols-3 gap-8">
            {/* Feature 1 */}
            <div className="card">
              <div className="flex items-center justify-center w-12 h-12 bg-accent-orange text-white rounded-lg mb-4">
                <Code2 size={24} />
              </div>
              <h3 className="text-xl font-semibold mb-2">Multi-Language Support</h3>
              <p className="text-text-secondary">
                Write solutions in Python, JavaScript, C++, or Java. Code runs on real servers instantly.
              </p>
            </div>

            {/* Feature 2 */}
            <div className="card">
              <div className="flex items-center justify-center w-12 h-12 bg-accent-green text-white rounded-lg mb-4">
                <Brain size={24} />
              </div>
              <h3 className="text-xl font-semibold mb-2">AI Explanations</h3>
              <p className="text-text-secondary">
                Get Claude-powered explanations, hints, and approach recommendations for every problem.
              </p>
            </div>

            {/* Feature 3 */}
            <div className="card">
              <div className="flex items-center justify-center w-12 h-12 bg-accent-blue text-white rounded-lg mb-4">
                <Zap size={24} />
              </div>
              <h3 className="text-xl font-semibold mb-2">Instant Feedback</h3>
              <p className="text-text-secondary">
                Submit your solution and get immediate feedback on test case results and performance metrics.
              </p>
            </div>
          </div>
        </div>
      </section>

      {/* CTA Section */}
      <section className="py-20 px-4 bg-secondary">
        <div className="max-w-2xl mx-auto text-center">
          <h2 className="text-3xl font-bold mb-4">Ready to Interview?</h2>
          <p className="text-text-secondary mb-8">
            Join thousands of developers preparing for their dream roles.
          </p>
          <Link
            to="/signup"
            className="btn btn-primary px-8 py-3 text-lg inline-block"
          >
            Get Started Free
          </Link>
        </div>
      </section>
    </div>
  )
}

export default Home

