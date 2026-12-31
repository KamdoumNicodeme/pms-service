export type Preference = 'YES' | 'NO';
export type CheckAnswer = Preference | 'NA';
export type TaskStatus = 'Opened' | 'On hold' | 'Rejected' | 'Completed';

export interface Fund {
  id: string;
  type: 'PCP' | 'SAF';
  fundRisk: string;
  policyRisk: string;
  advisorId: string;
  advisorName: string;
  imaType: string;
}

export interface ProfileValues {
  level: string;
  date: string;
  deviationSigned: boolean;
  specialisedAfter2024: boolean;
}

export interface SustainabilityValues {
  preference: Preference;
  taxonomy: number | null;
  sustainableInvestments: number | null;
  adverseImpacts: number | null;
}

export interface InvestmentTaskData {
  reference: string;
  policyNumber: string;
  caseOwner: string;
  brokerCode: string;
  transactionId: string;
  funds: Fund[];
  current: ProfileValues & {
    policyType: string;
    upgradeSigned: boolean;
    specialisedBefore2024: boolean;
    sustainability: Preference;
  };
  proposed: ProfileValues;
  sustainability: SustainabilityValues;
}

export const PROFILE_LEVELS = [
  '1 - Conservative',
  '2 - Moderate',
  '3 - Balanced',
  '4 - Active',
  '5 - Dynamic',
];

export const INVESTMENT_TASK: InvestmentTaskData = {
  reference: 'CLP_20250603_00003',
  policyNumber: '2201-123456',
  caseOwner: 'PCS – France Team',
  brokerCode: 'B/12345',
  transactionId: 'TX-003785',
  funds: [
    {
      id: '00521',
      type: 'PCP',
      fundRisk: '2 - Moderate',
      policyRisk: '2 - Moderate',
      advisorId: 'I/12345',
      advisorName: 'Camille Martin',
      imaType: 'Regular',
    },
    {
      id: '00982',
      type: 'SAF',
      fundRisk: '3 - Balanced',
      policyRisk: '2 - Moderate',
      advisorId: 'I/12789',
      advisorName: 'Alex Laurent',
      imaType: 'Advisory',
    },
  ],
  current: {
    level: '3 - Balanced',
    date: '2022-01-21',
    deviationSigned: false,
    specialisedBefore2024: true,
    specialisedAfter2024: false,
    policyType: 'C',
    upgradeSigned: false,
    sustainability: 'YES',
  },
  proposed: {
    level: '4 - Active',
    date: '2026-09-08',
    deviationSigned: true,
    specialisedAfter2024: true,
  },
  sustainability: {
    preference: 'NO',
    taxonomy: null,
    sustainableInvestments: null,
    adverseImpacts: null,
  },
};
