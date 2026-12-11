import { Link, Outlet } from 'react-router-dom';

export function AppLayout() {
  return (
    <div className="min-h-screen bg-slate-50">
      <header className="border-b border-slate-200 bg-brand-navy text-white">
        <div className="mx-auto flex max-w-6xl items-center justify-between px-6 py-3">
          <span className="text-base font-semibold tracking-tight">Procurement Hub</span>
          <nav className="flex gap-5 text-sm">
            <Link to="/" className="hover:underline">Dashboard</Link>
            <Link to="/procurement/units" className="hover:underline">Catalog Units</Link>
          </nav>
        </div>
      </header>
      <main className="mx-auto max-w-6xl px-6 py-8">
        <Outlet />
      </main>
    </div>
  );
}
