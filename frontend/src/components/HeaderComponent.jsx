import React from 'react'

const HeaderComponent = () => {
  return (
    <div>
      <header>
        <nav className='navbar navbar-dark bg-dark'>
          <a className="navbar-brand" href="localhost:8080/api/employees">Employee Management Sytem</a>
        </nav>
      </header>
    </div>
  )
}

export default HeaderComponent
