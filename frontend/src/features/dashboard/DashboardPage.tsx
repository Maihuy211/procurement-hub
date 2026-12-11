import { ResponsiveContainer, BarChart, Bar, XAxis, YAxis, Tooltip } from 'recharts';

const foundationMetrics = [
  { stage: 'PR', count: 12 },
  { stage: 'RFQ', count: 8 },
  { stage: 'PO', count: 6 },
  { stage: 'GR', count: 5 },
];

export function DashboardPage() {
  return (
    <section className="space-y-6">
      <div>
        <h1 className="text-2xl font-semibold text-slate-900">Procurement Hub Foundation</h1>
        <p className="mt-1 text-sm text-slate-600">
          Feature-based React + TypeScript shell connected to GW-01 API Gateway.
        </p>
      </div>

      <div className="rounded-lg border border-slate-200 bg-white p-5">
        <h2 className="mb-4 text-sm font-semibold text-slate-800">Lifecycle Volume (Sample Foundation View)</h2>
        <div className="h-64 w-full">
          <ResponsiveContainer width="100%" height="100%">
            <BarChart data={foundationMetrics}>
              <XAxis dataKey="stage" />
              <YAxis allowDecimals={false} />
              <Tooltip />
              <Bar dataKey="count" fill="#1E3A5F" radius={[4, 4, 0, 0]} />
            </BarChart>
          </ResponsiveContainer>
        </div>
      </div>
    </section>
  );
}
