import { Landmark, Palette } from 'lucide-react';
import { LiaSection } from '../types';

interface DashboardContentProps {
  onNavigate: (section: LiaSection) => void;
}

export function DashboardContent({ onNavigate }: DashboardContentProps) {
  return (
    <div className="space-y-5">
      <section className="space-y-1.5">
        <h1 className="text-2xl font-bold tracking-tight text-[#1C2A40] dark:text-[#EAF0FA] sm:text-3xl">
          Salam, selamat datang.
        </h1>
        <p className="text-sm text-[#1C2A40]/68 dark:text-[#EAF0FA]/70 sm:text-base">
          Pusat kendali dan ruang berkarya LYCEUM.
        </p>
      </section>

      <section
        aria-label="AINUN CORE"
        className="rounded-3xl bg-[#243B63] p-6 text-white shadow-sm sm:p-7"
      >
        <div className="flex flex-col gap-3.5">
          <div className="flex items-center gap-3">
            <div className="flex h-11 w-11 shrink-0 items-center justify-center rounded-full bg-white/14 text-sm font-black tracking-wider text-white">
              IX
            </div>
            <div>
              <h2 className="text-base font-bold tracking-wide text-white">
                AINUN CORE
              </h2>
              <p className="text-xs text-white/72">Pusat kecerdasan LYCEUM</p>
            </div>
          </div>

          <p className="whitespace-pre-line text-base leading-relaxed font-semibold text-white sm:text-lg">
            {'Kami tidak sekadar menciptakan.\nKami merancang karya yang bermakna.'}
          </p>

          <p className="text-[11px] font-medium text-white/70">
            Fondasi aplikasi LIA • Versi 0.1.0
          </p>
        </div>
      </section>

      <section className="space-y-3">
        <h2 className="text-lg font-bold text-[#1C2A40] dark:text-[#EAF0FA] sm:text-xl">
          Ruang utama
        </h2>

        <div className="grid grid-cols-2 gap-3 sm:gap-4">
          <button
            type="button"
            onClick={() => onNavigate(LiaSection.Akademi)}
            className="group flex flex-col items-start gap-2.5 rounded-[20px] border border-[var(--lia-border)] bg-[#FFFFFF] p-4 text-left transition-transform duration-150 hover:-translate-y-0.5 focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-[#243B63] dark:bg-[#19263A] dark:focus-visible:outline-[#9DB9E8] sm:p-5"
          >
            <span className="flex h-10 w-10 items-center justify-center rounded-xl bg-[#243B63]/8 text-[#243B63] dark:bg-[#9DB9E8]/15 dark:text-[#9DB9E8]">
              <Landmark className="h-5 w-5" aria-hidden="true" />
            </span>
            <div className="space-y-0.5">
              <div className="text-base font-bold text-[#1C2A40] dark:text-[#EAF0FA]">
                Akademi
              </div>
              <div className="text-xs text-[#1C2A40]/65 dark:text-[#EAF0FA]/68">
                Belajar &amp; pengetahuan
              </div>
            </div>
          </button>

          <button
            type="button"
            onClick={() => onNavigate(LiaSection.Studio)}
            className="group flex flex-col items-start gap-2.5 rounded-[20px] border border-[var(--lia-border)] bg-[#FFFFFF] p-4 text-left transition-transform duration-150 hover:-translate-y-0.5 focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-[#243B63] dark:bg-[#19263A] dark:focus-visible:outline-[#9DB9E8] sm:p-5"
          >
            <span className="flex h-10 w-10 items-center justify-center rounded-xl bg-[#C5A66A]/15 text-[#9A7B3E] dark:bg-[#C5A66A]/18 dark:text-[#C5A66A]">
              <Palette className="h-5 w-5" aria-hidden="true" />
            </span>
            <div className="space-y-0.5">
              <div className="text-base font-bold text-[#1C2A40] dark:text-[#EAF0FA]">
                Studio
              </div>
              <div className="text-xs text-[#1C2A40]/65 dark:text-[#EAF0FA]/68">
                Karya &amp; kreativitas
              </div>
            </div>
          </button>
        </div>
      </section>

      <section className="rounded-[20px] border border-[var(--lia-border)] bg-[#FFFFFF] p-5 dark:bg-[#19263A]">
        <h3 className="text-sm font-bold text-[#1C2A40] dark:text-[#EAF0FA] sm:text-base">
          Status fondasi
        </h3>
        <p className="mt-1.5 text-sm leading-relaxed text-[#1C2A40]/70 dark:text-[#EAF0FA]/72">
          Antarmuka awal telah disiapkan. Fitur akun, sinkronisasi, dan simulasi
          dunia akan dirancang pada tahap berikutnya.
        </p>
      </section>
    </div>
  );
}
